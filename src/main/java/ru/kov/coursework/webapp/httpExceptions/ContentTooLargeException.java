package ru.kov.coursework.webapp.httpExceptions;

public class ContentTooLargeException extends HttpException {
    public ContentTooLargeException() {
        super("Content too large");
    }
}
