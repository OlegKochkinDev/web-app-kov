package ru.kov.coursework.webapp.processors;

import com.google.gson.Gson;
import ru.kov.coursework.webapp.context.SessionContext;
import ru.kov.coursework.webapp.context.StandartResponses;
import ru.kov.coursework.webapp.httpExceptions.BadRequestException;
import ru.kov.coursework.webapp.httpExceptions.HttpException;
import ru.kov.coursework.webapp.services.ItemService;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class GetItemByIdProcessor implements Processor {

    private ItemService itemService;
    private final List<String> acceptables;

    public GetItemByIdProcessor(ItemService itemService) {
        this.itemService = itemService;
        this.acceptables = new ArrayList<>();
        this.acceptables.add("application/json");
        this.acceptables.add("*/*");
    }

    @Override
    public void process(SessionContext context) throws HttpException {

        String accept = new AcceptChecker(acceptables,
                Arrays.asList(context.getRequest().getHeaderByKey("Accept").split(",")))
                .check();

        long id = -1;
        try {
            id = Long.parseLong(context.getParam("id"));
        } catch (NumberFormatException e) {
            throw new BadRequestException();
        }
        if (id < 0) {
            throw new BadRequestException();
        }

        Gson gson = new Gson();
        String result = gson.toJson(itemService.getItemById(id));

        context.setResponse(StandartResponses.getResponseOk());
        context.getResponse().setBody(result);

    }
}
