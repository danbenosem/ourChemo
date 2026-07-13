package ng.ourChemo.data.repositories;

import ng.ourChemo.data.models.DispensedDrug;
import ng.ourChemo.data.models.DispensedDrugs;

import java.util.ArrayList;

public interface DispensedDrugsRepository {

    DispensedDrug save(DispensedDrug dispensedDrug);

    long count();

    DispensedDrug findById(int id);

    boolean existsById(int id);

    ArrayList<DispensedDrug> findAll();

    void deleteById(int id);

    void delete(DispensedDrug dispensedDrug);

    void deleteAll();

    ArrayList<DispensedDrug> saveAll(ArrayList<DispensedDrug> dispensedDrugs);
}