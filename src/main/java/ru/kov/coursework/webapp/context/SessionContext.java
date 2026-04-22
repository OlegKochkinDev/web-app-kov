package ru.kov.coursework.webapp.context;

import ru.kov.coursework.webapp.httpExceptions.InternalServerErrorException;
import ru.kov.coursework.webapp.property.PropertyManager;

import java.io.IOException;
import java.io.OutputStream;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.util.HashMap;
import java.util.Map;

public class SessionContext {

    Request request;
    Response response;
    OutputStream outputStream;
    private Map<String, String> params;


    public SessionContext(Request request, OutputStream outputStream) {
        this.request = request;
        this.outputStream = outputStream;
        this.params = new HashMap<>();
    }

    public Request getRequest() {
        return request;
    }

    public void addParam(String key, String value) {
        params.put(key, value);
    }

    public String getParam(String key) {
        return params.get(key);
    }


    public void sendResponse() {
        int maxResponseSize = Integer.parseInt(PropertyManager.properties().getProperty("MAX_BYTE_FOR_RESPONCE"));

        if (response.getBody().length()  > maxResponseSize) {
            response = StandartResponses.getResponse413();
        }

        if (response.getFile() != null) {
            if (response.getFile().length() > maxResponseSize) {
                response = StandartResponses.getResponse413();
            }
        }



        try {
            outputStream.write(response.getRawResponse().getBytes(StandardCharsets.UTF_8));
            if (response.isFileExists()) {
                outputStream.write(Files.readAllBytes(response.getFile().toPath()));
            }
        } catch (IOException e) {
            throw new InternalServerErrorException();
        }

    }

    public Response getResponse() {
        return response;
    }

    public void setResponse(Response response) {
        this.response = response;
    }




}
