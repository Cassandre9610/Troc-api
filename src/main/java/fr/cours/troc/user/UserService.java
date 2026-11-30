package fr.cours.troc.user;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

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
        return users.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Utilisateur " + id + " introuvable"));
    }

    public User edit(Long id, User user) {
        this.findById(id);
        return users.edit(id, user);
    }

    public void deleteById(Long id) {
        this.findById(id);
        users.deleteById(id);
    }
}
