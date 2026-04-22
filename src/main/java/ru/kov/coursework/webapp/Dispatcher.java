package ru.kov.coursework.webapp;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import ru.kov.coursework.webapp.context.SessionContext;
import ru.kov.coursework.webapp.httpExceptions.ContentTooLargeException;
import ru.kov.coursework.webapp.httpExceptions.HttpException;
import ru.kov.coursework.webapp.httpExceptions.MethodNotAllowedException;
import ru.kov.coursework.webapp.httpExceptions.NotFoundException;
import ru.kov.coursework.webapp.processors.*;
import ru.kov.coursework.webapp.services.ItemService;

import java.util.*;
import java.util.regex.Matcher;

public class Dispatcher {
    private static final Logger log = LogManager.getLogger(Dispatcher.class);
    Map<RequestType, Processor> processors;

    public Dispatcher() {
        processors = new HashMap<>();
        ItemService itemService = new ItemService();
        processors.put(new RequestType(HttpMethods.GET, "items"), new GetItemsProcessor(itemService));
        processors.put(new RequestType(HttpMethods.GET, "items/{id}"), new GetItemByIdProcessor(itemService));
        processors.put(new RequestType(HttpMethods.POST, "items"), new PostItemProcessor(itemService));
        processors.put(new RequestType(HttpMethods.PUT, "items"), new PutItemProcessor(itemService));
        processors.put(new RequestType(HttpMethods.DELETE, "items/{id}"), new DeleteItemProcessor(itemService));
        processors.put(new RequestType(HttpMethods.GET, "{filename}"), new GetFileProcessor());
    }


    public void dispatch(SessionContext context) throws HttpException {
        Processor processor = route(context);
        if (processor == null) {
            throw new NotFoundException();
        }
        processor.process(context);
    }


    public Processor route(SessionContext context) throws HttpException {
        boolean findPath = false;
        boolean findMethod = false;
        for (RequestType rt : processors.keySet()) {
            Matcher matcher = rt.getPattern().matcher(context.getRequest().getUri());
            if (matcher.matches()) {
                findPath = true;
                if (context.getRequest().getMethod().equals(rt.getMethod())) {
                    readParamFromUri(context.getRequest().getUri(), rt.getUri(), context);
                    return processors.get(rt);
                }
            }
        }
        if (!findPath) {
            throw new NotFoundException();
        } else if (!findMethod) {
            throw new MethodNotAllowedException();
        }
        return null;
    }

    public void readParamFromUri(String uri, String uriDispatch, SessionContext context) {
        List<String> patternParts = Arrays.asList(uriDispatch.split("/"));
        List<String> uriParts = Arrays.asList(context.getRequest().getUri().split("/"));
        for (int i = 0; i < uriParts.size(); i++) {
            String uriPart = uriParts.get(i);
            String patternPart = patternParts.get(i);
            if (patternPart.indexOf("{") == 0) {
                context.addParam(patternPart.substring(1, patternPart.length() - 1), uriPart);
            }
        }
    }

}
