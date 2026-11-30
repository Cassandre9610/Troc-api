package fr.cours.troc.item;

import java.util.List;

public interface ItemRepository {
    public Item save(Item item);
    public List<Item> findAll();
}
