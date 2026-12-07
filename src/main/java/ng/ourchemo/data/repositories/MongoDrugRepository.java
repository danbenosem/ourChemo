package ng.ourchemo.data.repositories;

import ng.ourchemo.data.models.Drug;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface MongoDrugRepository extends MongoRepository<Drug, String> {

    Drug findDrugById(String id);
}
