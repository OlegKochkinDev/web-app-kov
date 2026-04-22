package ru.kov.coursework.webapp.httpExceptions;

public class MethodNotAllowedException extends HttpException {
    public MethodNotAllowedException() {
        super("Method Not Allowed");
    }
}
