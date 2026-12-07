package ng.ourchemo.data.repositories;

import ng.ourchemo.data.models.Sale;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class DispensedDrugsRepositoryImpl implements DispensedDrugsRepository {

    private MongoDispensedDrugsRepository mongoDispensedDrugsRepository;

    public DispensedDrugsRepositoryImpl(MongoDispensedDrugsRepository mongoDispensedDrugsRepository) {
        this.mongoDispensedDrugsRepository = mongoDispensedDrugsRepository;
    }

    @Override
    public Sale save(Sale sale) {
        return mongoDispensedDrugsRepository.save(sale);
    }

    @Override
    public List<Sale> findAll() {
        return mongoDispensedDrugsRepository.findAll();
    }
}
