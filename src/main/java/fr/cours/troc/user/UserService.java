package fr.cours.troc.user;

import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class UserService {

    private final UserRepository users;

    public UserService(UserRepository users) {  // injecté par Spring,
        this.users = users;
    }

    public User create(User user) {
        return users.save(user);
    }

    public List<User> findAll() {
        return users.findAll();
    }

    public User findById(Long id) {
        return users.findById(id);
    }
}
