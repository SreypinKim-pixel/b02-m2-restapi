package kh.edu.istad.restapi.repository;


import kh.edu.istad.restapi.model.User;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;


@Repository
public class UserRepository {

    private List<User> users;

    public UserRepository(){
        users = new ArrayList<>();
        User usrAdmin = new User(UUID.randomUUID(), "Admin", "kakakkww", "hellao@gmail.com", true );
        User usrCustomer = new User(UUID.randomUUID(), "Customer", "k232akkww", "pin@gmail.com", true );
        User usrEditor = new User(UUID.randomUUID(), "Editor", "k2543akkww", "chilly@gmail.com", true );
        users.add(usrAdmin);
        users.add(usrCustomer);
        users.add(usrEditor);
    }

    public List<User> selectAll() {
        return users;
    }

    public Optional<User> selectById(UUID id) {
        return users.stream()
                .filter(user -> user.getId().equals(id))
                .findFirst();
    }

    public User insert(User user) {
        user.setId(UUID.randomUUID());
        users.add(user);
        return user;
    }

    public void deleteById(UUID id) {
        boolean isDeleted = users.removeIf(
                user -> user.getId().equals(id)
        );

        if (!isDeleted) {
            throw new RuntimeException("User not found with ID: " + id);
        }
    }
}
