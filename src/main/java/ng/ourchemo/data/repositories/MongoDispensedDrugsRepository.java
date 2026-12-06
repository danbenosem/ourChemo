package ng.ourchemo.data.repositories;

import ng.ourchemo.data.models.Sale;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class MongoDispensedDrugsRepository implements DispensedDrugsRepository {

    private MongoTemplate mongoTemplate;

    public MongoDispensedDrugsRepository(MongoTemplate mongoTemplate) {
        this.mongoTemplate = mongoTemplate;
    }

    @Override
    public Sale save(Sale sale) {
        return mongoTemplate.save(sale);
    }

    @Override
    public ArrayList<Sale> findAll() {
        List<Sale> savedSales = mongoTemplate.findAll(Sale.class);
        ArrayList<Sale> sales = new ArrayList<Sale>();

        for (int i = 0; i < savedSales.size(); i++) {
            sales.add(savedSales.get(i));
        }

        return sales;
    }
}
