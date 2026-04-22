package ru.kov.coursework.webapp.httpExceptions;

public class BadRequestException extends HttpException {
    public BadRequestException() {
        super("Bad Request");
    }
}
