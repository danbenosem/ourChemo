package ng.ourchemo.data.repositories;

import ng.ourchemo.data.models.User;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.query.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class MongoUserRepository implements UserRepository {

    private MongoTemplate mongoTemplate;

    public MongoUserRepository(MongoTemplate mongoTemplate) {
        this.mongoTemplate = mongoTemplate;
    }

    @Override
    public User save(User user) {
        return mongoTemplate.save(user);
    }

    @Override
    public long count() {
        return mongoTemplate.count(new Query(), User.class);
    }

    @Override
    public User findById(String id) {
        return mongoTemplate.findById(id, User.class);
    }

    @Override
    public User findByUsername(String username) {
        List<User> savedUsers = mongoTemplate.findAll(User.class);

        for (int i = 0; i < savedUsers.size(); i++) {
            if (savedUsers.get(i).getUsername().equals(username)) {
                return savedUsers.get(i);
            }
        }

        return null;
    }
}
