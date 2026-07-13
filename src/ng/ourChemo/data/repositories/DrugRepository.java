package ng.ourChemo.data.repositories;

import ng.ourChemo.data.models.Drug;

import java.util.ArrayList;

public interface DrugRepository {

    Drug save(Drug drug);

    long count();

    Drug findById(int id);

    boolean existsById(int id);

    ArrayList<Drug> findAll();

    void deleteById(int id);

    void delete(Drug drug);

    void deleteAll();

    ArrayList<Drug> saveAll(ArrayList<Drug> drugs);
}