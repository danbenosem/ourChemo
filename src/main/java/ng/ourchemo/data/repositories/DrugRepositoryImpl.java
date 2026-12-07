package ng.ourchemo.data.repositories;

import ng.ourchemo.data.models.Drug;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class DrugRepositoryImpl implements DrugRepository {

    private MongoDrugRepository mongoDrugRepository;

    public DrugRepositoryImpl(MongoDrugRepository mongoDrugRepository) {
        this.mongoDrugRepository = mongoDrugRepository;
    }

    @Override
    public Drug save(Drug drug) {
        return mongoDrugRepository.save(drug);
    }

    @Override
    public long count() {
        return mongoDrugRepository.count();
    }

    @Override
    public Drug findDrugById(String id) {
        return mongoDrugRepository.findDrugById(id);
    }

    @Override
    public List<Drug> findAll() {
        return mongoDrugRepository.findAll();
    }
}
