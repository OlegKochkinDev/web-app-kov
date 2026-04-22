package ru.kov.coursework.webapp.context;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Response {

    private int statusCode;
    private String statusMessage;
    private String body = "";
    private Map<String, String> headers;
    private File file;

    public Response(int statusCode, String statusMessage) {
        this.statusCode = statusCode;
        this.statusMessage = statusMessage;
        this.headers = new HashMap<>();

    }

    public int getStatusCode() {
        return statusCode;
    }

    public void setStatusCode(int statusCode) {
        this.statusCode = statusCode;
    }

    public String getStatusMessage() {
        return statusMessage;
    }

    public void setStatusMessage(String statusMessage) {
        this.statusMessage = statusMessage;
    }

    public String getBody() {
        return body;
    }

    public void setBody(String body) {
        this.body = body;
    }

    public void appenBody(String appendPart, String separator) {
        this.body += appendPart + separator;
    }

    public void addHeader(String key, String value) {
        this.headers.put(key, value);
    }

    public String getRawResponse() {
        StringBuilder builder = new StringBuilder();
        builder.append("HTTP/1.1 " + statusCode + " " + statusMessage + "\r\n");
        for (String key : headers.keySet()) {
            builder.append(key + ": " + headers.get(key) + "\r\n");
        }
        builder.append("\r\n");

        if (file == null) {
            builder.append(body);
        }

        return builder.toString();
    }

    public boolean isFileExists() {
        if (file == null) {
            return false;
        }
        return file.exists();
    }

    public File getFile() {
        return file;
    }

    public void setFile(File file) {
        this.file = file;
    }
}
