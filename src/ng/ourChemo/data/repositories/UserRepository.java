package ng.ourChemo.data.repositories;

import ng.ourChemo.data.models.User;

import java.util.ArrayList;

public interface UserRepository {



    User save(User user);


    long count();

    User findById(int id);

    boolean existsById(int id);

    ArrayList<User> findAll();

    void deleteById(int id);

    void delete(User user);

    void deleteAll();

    ArrayList<User> saveAll(ArrayList<User> users);
}
