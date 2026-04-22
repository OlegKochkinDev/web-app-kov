package ru.kov.coursework.webapp.httpExceptions;

public class InternalServerErrorException extends HttpException {
    public InternalServerErrorException() {
        super("Internal Server Error");
    }
}
