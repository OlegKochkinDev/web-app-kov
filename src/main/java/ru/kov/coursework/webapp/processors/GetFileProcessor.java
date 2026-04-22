package ru.kov.coursework.webapp.processors;

import ru.kov.coursework.webapp.context.SessionContext;
import ru.kov.coursework.webapp.context.StandartResponses;
import ru.kov.coursework.webapp.httpExceptions.HttpException;
import ru.kov.coursework.webapp.httpExceptions.NotFoundException;


import java.io.File;
import java.nio.file.Path;
import java.nio.file.Paths;


public class GetFileProcessor implements Processor {


    @Override
    public void process(SessionContext context) throws HttpException {
        String filename = context.getParam("filename");
        if (filename == null) {
            throw new NotFoundException();
        }
        Path filePath = Paths.get("static/", filename);
        File file = filePath.toFile();
        context.setResponse(StandartResponses.getResponseOk());
        context.getResponse().addHeader("Content-Length", String.valueOf(file.length()));
        context.getResponse().setFile(file);
    }
}
