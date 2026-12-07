package ng.ourchemo.data.repositories;

import ng.ourchemo.data.models.User;

public interface UserRepository {

    User save(User user);

    long count();

    User findUserById(String id);

    User findUserByEmail(String email);
}
