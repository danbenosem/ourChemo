package ng.ourChemo.data.repositories;

import ng.ourChemo.data.models.Drug;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;

public interface DrugRepository extends MongoRepository<Drug, String> {
    List<Drug> findByBrandContainingIgnoreCaseOrNameContainingIgnoreCase(String brand, String name);
}
