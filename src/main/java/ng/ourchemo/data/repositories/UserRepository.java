package ng.ourchemo.data.repositories;

import ng.ourchemo.data.models.User;

public interface UserRepository {

    User save(User user);

    long count();

    User findById(String id);

    User findByUsername(String username);
}
