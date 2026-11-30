package fr.cours.troc.user;

import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
public class UserController {

    private UserService userService;

    public UserController(UserService userService){
        this.userService = userService;
    }

    @GetMapping("/users")
    public List<User> get() {
        return userService.findAll();
    }


    @PostMapping("/users")
    public User post(@RequestBody User user) {
        return userService.create(user);
    }
}
