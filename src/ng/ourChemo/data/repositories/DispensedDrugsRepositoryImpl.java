package ng.ourChemo.data.repositories;

import ng.ourChemo.data.models.DispensedDrug;

import java.util.ArrayList;

public class DispensedDrugsRepositoryImpl implements DispensedDrugsRepository {

    private ArrayList<DispensedDrug> dispensedDrugs = new ArrayList<>();
    private int count = 0;

    @Override
    public DispensedDrug save(DispensedDrug dispensedDrug) {
        dispensedDrugs.add(dispensedDrug);
        dispensedDrug.setId(++count);
        return dispensedDrug;
    }

    @Override
    public long count() {
        return dispensedDrugs.size();
    }

    @Override
    public DispensedDrug findById(int id) {
        for (DispensedDrug dispensedDrug : dispensedDrugs) {
            if (dispensedDrug.getId() == id)
                return dispensedDrug;
        }
        throw new IllegalArgumentException("invalid id");
    }

    @Override
    public boolean existsById(int id) {
        for (DispensedDrug dispensedDrug : dispensedDrugs) {
            if (dispensedDrug.getId() == id)
                return true;
        }
        return false;
    }

    @Override
    public ArrayList<DispensedDrug> findAll() {
        ArrayList<DispensedDrug>copy= new ArrayList<>(dispensedDrugs);
        return copy;
    }

    @Override
    public void deleteById(int id) {
        DispensedDrug dispensedDrug = findById(id);
        dispensedDrugs.remove(dispensedDrug);
    }

    @Override
    public void delete(DispensedDrug dispensedDrug) {
        dispensedDrugs.remove(dispensedDrug);
    }

    @Override
    public void deleteAll() {
        dispensedDrugs.clear();
    }

    @Override
    public ArrayList<DispensedDrug> saveAll(ArrayList<DispensedDrug> dispensedDrugs) {
        for (DispensedDrug dispensedDrug : dispensedDrugs) {
            save(dispensedDrug);
        }
        return dispensedDrugs;
    }
}