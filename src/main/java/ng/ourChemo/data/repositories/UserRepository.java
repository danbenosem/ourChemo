package ng.ourChemo.data.repositories;

import ng.ourChemo.data.models.User;

public interface UserRepository {

    User save(User user);

    long count();

    User findById(String id);

    User findByUsername(String username);
}
