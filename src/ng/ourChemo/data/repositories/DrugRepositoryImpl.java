package ng.ourChemo.data.repositories;

import ng.ourChemo.data.models.Drug;
import ng.ourChemo.data.models.User;

import java.util.ArrayList;

public class DrugRepositoryImpl implements DrugRepository {

    private ArrayList<Drug> drugs = new ArrayList<>();
    private int count = 0;

    @Override
    public Drug save(Drug drug) {
        drugs.add(drug);
        drug.setId(++count);
        return drug;
    }

    @Override
    public long count() {
        return drugs.size();
    }

    @Override
    public Drug findById(int id) {
        for (Drug drug : drugs) {
            if (drug.getId() == id)
                return drug;
        }
        throw new IllegalArgumentException("invalid id");
    }

    @Override
    public boolean existsById(int id) {
        for (Drug drug : drugs) {
            if (drug.getId() == id)
                return true;
        }
        return false;
    }

    @Override
    public ArrayList<Drug> findAll() {

        ArrayList<Drug>copy =new ArrayList<>(drugs);
        return copy;
    }
    @Override
    public void deleteById(int id) {
        Drug drug = findById(id);
        drugs.remove(drug);
    }

    @Override
    public void delete(Drug drug) {
        drugs.remove(drug);
    }

    @Override
    public void deleteAll() {
        drugs.clear();
    }

    @Override
    public ArrayList<Drug> saveAll(ArrayList<Drug> drugs) {
        for (Drug drug : drugs) {
            save(drug);
        }
        return drugs;
    }
}