package ru.kov.coursework.webapp.httpExceptions;

public class RequestHeaderOrCookieTooLargeException extends RuntimeException {
    public RequestHeaderOrCookieTooLargeException() {
        super("Request Header Or Cookie Too Large");
    }
}
