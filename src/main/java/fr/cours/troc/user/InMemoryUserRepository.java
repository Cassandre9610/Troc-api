package fr.cours.troc.user;

import org.springframework.stereotype.Repository;

import java.util.*;
import java.util.concurrent.atomic.AtomicLong;

@Repository
public class InMemoryUserRepository implements UserRepository{

    private final Map<Long, User> users = new HashMap<>();
    private final AtomicLong nextId = new AtomicLong(1);

    @Override
    public User save(User user) {
        while (users.get(nextId.get()) != null){
            nextId.getAndIncrement();
        }
        user.setId(nextId.get());
        users.put(user.getId(), user);
        return user;
    }

    @Override
    public List<User> findAll() {
        return new ArrayList<>(users.values());
    }

    @Override
    public Optional<User> findById(Long id) {
        return Optional.ofNullable(users.get(id));
    }

    @Override
    public User edit(Long id, User user) {
        user.setId(id);
        users.put(id, user);
        return user;
    }

    @Override
    public void deleteById(Long id) {
        users.remove(id);
    }
}
