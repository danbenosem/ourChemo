package ng.ourchemo.data.repositories;

import ng.ourchemo.data.models.Drug;
import java.util.List;

public interface DrugRepository {

    Drug save(Drug drug);

    long count();

    Drug findDrugById(String id);

    List<Drug> findAll();
}
