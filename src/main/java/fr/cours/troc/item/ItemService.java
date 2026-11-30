package fr.cours.troc.item;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ItemService {
    private final ItemRepository items;

    public ItemService(ItemRepository items) {  // injecté par Spring,
        this.items = items;
    }

    public Item create(Item item){
        return items.save(item);
    }

    public List<Item> findAll() {
        return items.findAll();
    }
}
