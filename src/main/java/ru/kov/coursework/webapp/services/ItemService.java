package ru.kov.coursework.webapp.services;

import ru.kov.coursework.webapp.httpExceptions.BadRequestException;
import ru.kov.coursework.webapp.repository.ItemConnection;
import ru.kov.coursework.webapp.repository.ItemDto;

import java.util.ArrayList;
import java.util.List;

public class ItemService {


    public synchronized void createItem(ItemDto itemDto) {
        ItemConnection itemConnection = new ItemConnection();
        itemConnection.insertItem(itemDto);
    }

    public synchronized void deleteItem(long id) {
        ItemConnection itemConnection = new ItemConnection();
        itemConnection.delete(id);
    }

    public synchronized List<ItemDto> getAllItems() {
        List<ItemDto> items = new ArrayList<>();
        ItemConnection itemConnection = new ItemConnection();
        items = itemConnection.selectAll();
        return items;
    }

    public synchronized ItemDto getItemById(long id) {
        ItemDto item = null;
        ItemConnection itemConnection = new ItemConnection();
        item = itemConnection.selectById(id);
        if (item == null) {
            throw new BadRequestException();
        }
        return item;
    }

    public synchronized void updateItem(ItemDto itemDto) {
        ItemConnection itemConnection = new ItemConnection();
        itemConnection.update(itemDto);
    }


}
