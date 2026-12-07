package ng.ourchemo.data.repositories;

import ng.ourchemo.data.models.User;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface MongoUserRepository extends MongoRepository<User, String> {

    User findUserById(String id);

    User findUserByEmail(String email);
}
