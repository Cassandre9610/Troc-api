package fr.cours.troc.item;

import org.springframework.stereotype.Service;

@Service
public class ItemService {
    private final ItemRepository items;

    public ItemService(ItemRepository items) {  // injecté par Spring,
        this.items = items;
    }

    public void create(){

    }
}
