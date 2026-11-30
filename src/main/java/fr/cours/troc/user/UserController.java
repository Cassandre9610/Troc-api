package fr.cours.troc.user;

import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
public class UserController {

    @GetMapping("/users")
    public List<User> get() {
        return new ArrayList<>();
    }

    @PostMapping("/users")
    public User post(@RequestBody User user) {
        return null;
    }
}
