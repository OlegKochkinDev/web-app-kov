package ru.kov.coursework.webapp.processors;

import com.google.gson.Gson;
import ru.kov.coursework.webapp.context.SessionContext;
import ru.kov.coursework.webapp.context.StandartResponses;
import ru.kov.coursework.webapp.httpExceptions.HttpException;
import ru.kov.coursework.webapp.repository.ItemDto;
import ru.kov.coursework.webapp.services.ItemService;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class PostItemProcessor implements Processor {
    private ItemService itemService;
    private final List<String> acceptables;

    public PostItemProcessor(ItemService itemService) {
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
        Gson gson = new Gson();
        ItemDto item = gson.fromJson(context.getRequest().getBody(), ItemDto.class);
        itemService.createItem(item);
        context.setResponse(StandartResponses.getResponse201Created());
    }
}
