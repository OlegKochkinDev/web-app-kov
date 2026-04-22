package ru.kov.coursework.webapp;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import ru.kov.coursework.webapp.context.Request;
import ru.kov.coursework.webapp.context.SessionContext;
import ru.kov.coursework.webapp.context.StandartResponses;
import ru.kov.coursework.webapp.httpExceptions.*;
import ru.kov.coursework.webapp.property.PropertyManager;

import java.io.*;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class HttpServer {

    private final int port;
    private ServerSocket serverSocket;
    public ExecutorService executor;

    private static final Logger logger = LogManager.getLogger(HttpServer.class.getName());


    public HttpServer(int port, int threadCount) {
        this.port = port;
        this.executor = Executors.newFixedThreadPool(threadCount);
    }

    public void start() {
        try (ServerSocket serverSocket = new ServerSocket(port)) {
            logger.info("Сервер запущен на порту: " + port);
            while (true) {
                Socket socket = serverSocket.accept();
                executor.execute(() -> {
                    try (Socket s = socket;
                         InputStream in = s.getInputStream();
                         OutputStream out = s.getOutputStream();
                    ) {
                        logger.info("Новое соединение " + socket.getPort());
                        process(in, out);
                    } catch (IOException | InterruptedException e) {
                        logger.error(e);
                    }
                });
            }

        } catch (IOException e) {
            logger.error(e);
        }
    }

    public void process(InputStream inputStream, OutputStream outputStream) throws IOException, InterruptedException {
        String rawRequest = "";
        int maxResponseSize = Integer.parseInt(PropertyManager.properties().getProperty("MAX_BYTE_FOR_RESPONCE"));
        try {
            rawRequest = readRequest(inputStream);
        } catch (ContentTooLargeException e) {
            logger.error(e);
        }
        if (rawRequest.isEmpty()) {
            return;
        }

        Request request = new Request(rawRequest);
        if (request.getHeadersLength() > maxResponseSize) {
            throw new RequestHeaderOrCookieTooLargeException();
        }
        SessionContext context = new SessionContext(request, outputStream);
        Dispatcher dispatcher = new Dispatcher();
        try {
            dispatcher.dispatch(context);
        } catch (BadRequestException e) {
            context.setResponse(StandartResponses.getResponse400());
        } catch (ContentTooLargeException e) {
            context.setResponse(StandartResponses.getResponse413());
        } catch (InternalServerErrorException e) {
            context.setResponse(StandartResponses.getResponse500());
        } catch (MethodNotAllowedException e) {
            context.setResponse(StandartResponses.getResponseMethodNotAllowed());
        } catch (NotAcceptableException e) {
            context.setResponse(StandartResponses.getResponseNotAcceptable());
        } catch (NotFoundException e) {
            context.setResponse(StandartResponses.getResponse404());
        } catch (RequestHeaderOrCookieTooLargeException e) {
            context.setResponse(StandartResponses.getResponse400HeaderTooLarge());
        } catch (HttpException e) {
            logger.error(e.getMessage());
        } finally {
            context.sendResponse();
        }
    }


    public String readRequest(InputStream inputStream) throws IOException, ContentTooLargeException {
        BufferedReader reader = new BufferedReader(new InputStreamReader(inputStream));
        StringBuilder request = new StringBuilder();
        int maxRequestLength = Integer.parseInt(PropertyManager.properties().getProperty("MAX_BYTE_FOR_REQUEST"));
        String line;
        int contentLength = 0;

        while ((line = reader.readLine()) != null) {
            maxRequestLength -= line.length();
            if (maxRequestLength < 0) {
                throw new ContentTooLargeException();
            }
            if (line.isEmpty()) {
                request.append(line).append("\r\n");
                break;
            }
            request.append(line).append("\r\n");
            if (line.toLowerCase().startsWith("content-length:")) {
                contentLength = Integer.parseInt(line.split(":")[1].trim());
            }
        }
        if (request.length() < 1) {
            return request.toString();
        }
        if (request.length() > maxRequestLength) {
            throw new ContentTooLargeException();
        }
        request.append("\r\n");

        if (contentLength > 0) {
            char[] body = new char[contentLength];
            int read = 0;
            while (read < contentLength) {
                int r = reader.read(body, read, contentLength - read);
                if (r == -1) break;
                read += r;
            }
            request.append(body, 0, read);
        }
        return request.toString();
    }


}


