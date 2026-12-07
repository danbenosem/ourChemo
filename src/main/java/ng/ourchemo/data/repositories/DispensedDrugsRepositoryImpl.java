package ng.ourchemo.data.repositories;

import ng.ourchemo.data.models.Sale;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class DispensedDrugsRepositoryImpl implements DispensedDrugsRepository {

    private SaleDataRepository mongoDispensedDrugsRepository;

    public DispensedDrugsRepositoryImpl(SaleDataRepository mongoDispensedDrugsRepository) {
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
