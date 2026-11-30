package fr.cours.troc.user;

import org.springframework.stereotype.Service;

@Service
public class UserService {

    private final UserRepository users;

    public UserService(UserRepository users) {  // injecté par Spring,
        this.users = users;
    }
}
