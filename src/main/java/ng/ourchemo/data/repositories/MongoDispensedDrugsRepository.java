package ng.ourchemo.data.repositories;

import ng.ourchemo.data.models.Sale;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface MongoDispensedDrugsRepository extends MongoRepository<Sale, String> {
}
