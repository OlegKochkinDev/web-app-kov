package ru.kov.coursework.webapp.context;

import java.io.File;
import java.nio.file.Path;
import java.nio.file.Paths;

public class StandartResponses {



    public static Response getResponseOk() {
        Response response = new Response(200, "OK");
        response.addHeader("Connection", "close");
        return response;
    }

    public static Response getResponse201Created() {
        Response response = new Response(201, "Created");
        response.addHeader("Connection", "close");
        return response;
    }

    public static Response getResponse204NoContent() {
        Response response = new Response(204, "No Content");
        response.addHeader("Connection", "close");
        return response;
    }

    public static Response getResponse413() {
        Response response = new Response(413, "Content too large");
        response.addHeader("Connection", "close");
        return response;
    }

    public static Response getResponse400HeaderTooLarge() {
        Response response = new Response(400, "Request Header Or Cookie Too Large");
        response.addHeader("Connection", "close");
        return response;
    }

    public static Response getResponseMethodNotAllowed() {
        Response response = new Response(405, "Method Not Allowed");
        response.addHeader("Connection", "close");
        return response;
    }

    public static Response getResponseNotAcceptable() {
        Response response = new Response(406, "Not Acceptable");
        response.addHeader("Connection", "close");
        return response;
    }

    public static Response getResponse500() {
        Response response = new Response(500, "Internal Server Error");
        Path filePath = Paths.get("static/", "InternalServerError.html");
        File file = filePath.toFile();
        response.setFile(file);
        response.addHeader("Content-Length", String.valueOf(file.length()));
        response.addHeader("Connection", "close");
        return response;
    }

    public static Response getResponse404() {
        Response response = new Response(404, "Not Found");
        Path filePath = Paths.get("static/", "NotFound.html");
        File file = filePath.toFile();
        response.setFile(file);
        response.addHeader("Content-Length", String.valueOf(file.length()));
        response.addHeader("Connection", "close");
        return response;
    }

    public static Response getResponse400() {
        Response response = new Response(400, "Bad Request");
        Path filePath = Paths.get("static/", "NotFound.html");
        File file = filePath.toFile();
        response.setFile(file);
        response.addHeader("Content-Length", String.valueOf(file.length()));
        response.addHeader("Connection", "close");
        return response;
    }



}
