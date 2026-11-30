package fr.cours.troc.item;

import fr.cours.troc.user.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ItemService {
    private final ItemRepository items;
    private final UserRepository users;

    public ItemService(ItemRepository items, UserRepository users) {  // injecté par Spring
        this.items = items;
        this.users = users;
    }

    public Item create(Item item){
        if (users.findById(item.getOwnerId()) != null){
            return items.save(item);
        } else {
            throw new IllegalArgumentException("Owner id does not exist in users list.");
        }
    }

    public List<Item> findAll() {
        return items.findAll();
    }
}
