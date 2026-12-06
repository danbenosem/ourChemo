package ng.ourchemo.data.repositories;

import ng.ourchemo.data.models.Drug;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.query.Query;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class MongoDrugRepository implements DrugRepository {

    private MongoTemplate mongoTemplate;

    public MongoDrugRepository(MongoTemplate mongoTemplate) {
        this.mongoTemplate = mongoTemplate;
    }

    @Override
    public Drug save(Drug drug) {
        return mongoTemplate.save(drug);
    }

    @Override
    public long count() {
        return mongoTemplate.count(new Query(), Drug.class);
    }

    @Override
    public Drug findById(String id) {
        return mongoTemplate.findById(id, Drug.class);
    }

    @Override
    public ArrayList<Drug> findAll() {
        List<Drug> savedDrugs = mongoTemplate.findAll(Drug.class);
        ArrayList<Drug> drugs = new ArrayList<Drug>();

        for (int i = 0; i < savedDrugs.size(); i++) {
            drugs.add(savedDrugs.get(i));
        }

        return drugs;
    }
}
