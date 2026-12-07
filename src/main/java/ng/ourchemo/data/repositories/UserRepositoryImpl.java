package ng.ourchemo.data.repositories;

import ng.ourchemo.data.models.User;
import org.springframework.stereotype.Repository;

@Repository
public class UserRepositoryImpl implements UserRepository {

    private MongoUserRepository mongoUserRepository;

    public UserRepositoryImpl(MongoUserRepository mongoUserRepository) {
        this.mongoUserRepository = mongoUserRepository;
    }

    @Override
    public User save(User user) {
        return mongoUserRepository.save(user);
    }

    @Override
    public long count() {
        return mongoUserRepository.count();
    }

    @Override
    public User findUserById(String id) {
        return mongoUserRepository.findUserById(id);
    }

    @Override
    public User findUserByEmail(String email) {
        return mongoUserRepository.findUserByEmail(email);
    }
}
