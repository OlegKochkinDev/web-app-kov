package ru.kov.coursework.webapp.processors;

import ru.kov.coursework.webapp.context.SessionContext;
import ru.kov.coursework.webapp.context.StandartResponses;
import ru.kov.coursework.webapp.httpExceptions.BadRequestException;
import ru.kov.coursework.webapp.httpExceptions.HttpException;
import ru.kov.coursework.webapp.services.ItemService;


public class DeleteItemProcessor implements Processor {

    private ItemService itemService;


    public DeleteItemProcessor(ItemService itemService) {
        this.itemService = itemService;

    }

    @Override
    public void process(SessionContext context) throws HttpException {
        long id = -1;
        try{
        id = Long.parseLong(context.getParam("id"));
        }catch(NumberFormatException e){
            throw new BadRequestException();
        }
        if (id > 0){
            itemService.deleteItem(id);
        }
        context.setResponse(StandartResponses.getResponse204NoContent());
    }
}
