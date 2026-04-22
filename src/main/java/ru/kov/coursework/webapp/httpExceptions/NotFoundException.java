package ru.kov.coursework.webapp.httpExceptions;

public class NotFoundException extends HttpException {
    public NotFoundException() {
        super("Not Found");
    }
}
