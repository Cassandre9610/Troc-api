package fr.cours.troc.user;

import java.util.List;

public interface UserRepository {

    public User save(User user);
    public List<User> findAll();
    public User findById(Long id);
}
