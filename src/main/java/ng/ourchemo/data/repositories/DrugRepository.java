package ng.ourchemo.data.repositories;

import ng.ourchemo.data.models.Drug;

import java.util.ArrayList;

public interface DrugRepository {

    Drug save(Drug drug);

    long count();

    Drug findById(String id);

    ArrayList<Drug> findAll();
}
