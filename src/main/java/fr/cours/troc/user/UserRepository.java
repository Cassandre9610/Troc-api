package fr.cours.troc.user;

import java.util.List;
import java.util.Optional;

public interface UserRepository {

    User save(User user);
    List<User> findAll();
    Optional<User> findById(Long id);
    User edit(Long id, User user);
    void deleteById(Long id);
}
