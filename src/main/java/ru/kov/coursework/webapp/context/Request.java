package ru.kov.coursework.webapp.context;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import ru.kov.coursework.webapp.HttpMethods;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.StringReader;
import java.util.HashMap;
import java.util.Map;

public class Request {

    private static final Logger log = LogManager.getLogger(Request.class);


    private Map<String, String> headers;
    private HttpMethods method;
    private String uri;
    private String httpVersion;
    private String body;
    private int headersLength;


    public Request(String rawRequest) {
        parse(rawRequest);
    }


    public void parse(String rawRequest) {
            if (rawRequest == null) {
                return;
            }
            try (BufferedReader reader = new BufferedReader(new StringReader(rawRequest))) {
                String line;
                int index = 0;
                boolean isBody = false;
                StringBuilder strBody = new  StringBuilder();
                headers = new HashMap<String, String>();
                while ((line = reader.readLine()) != null) {
                    if (index == 0) {
                        method = HttpMethods.fromString(line.split(" ")[0]);
                        uri = line.split(" ")[1].substring(1, line.split(" ")[1].length());
                        httpVersion =  line.split(" ")[2];
                        index++;
                        continue;
                    }
                    if (line.isEmpty()){
                        isBody = true;
                        continue;
                    }
                    if (isBody) {
                        strBody.append(line);
                    } else {
                        headers.put(line.split(": ")[0], line.split(": ")[1]);
                    }
                }
                body = strBody.toString();
            } catch (IOException e) {
                log.error(e);
            }

            String accept = getHeaderByKey("Accept");
            if (accept == null) {
                addHeader("Accept", "*/*");
            }
        headersLength  = getHeadersLength();

    }


    public Map<String, String> getHeaders() {
        return headers;
    }

    public String getHeaderByKey(String key) {
        return headers.get(key);
    }

    public void addHeader(String key, String value) {
        headers.put(key, value);
    }

    public HttpMethods getMethod() {
        return method;
    }

    public String getUri() {
        return uri;
    }

    public String getHttpVersion() {
        return httpVersion;
    }

    public String getBody() {
        return body;
    }

    public int getHeadersLength() {
        int length = 0;
        for (String key : headers.keySet()) {
            length += (key + ": " + headers.get(key) + "\r\n").length();
        }
        return length;
    }

}
