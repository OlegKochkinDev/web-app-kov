package ru.kov.coursework.webapp.processors;

import ru.kov.coursework.webapp.context.SessionContext;
import ru.kov.coursework.webapp.httpExceptions.HttpException;

public interface Processor {

    void process(SessionContext context) throws HttpException;

}
