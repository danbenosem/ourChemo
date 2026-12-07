package ng.ourchemo.services;

import ng.ourchemo.data.models.Drug;
import ng.ourchemo.data.repositories.DrugRepository;
import ng.ourchemo.exception.DatabaseException;
import ng.ourchemo.exception.ValidationException;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

@Service
public class DrugService {

    private DrugRepository drugRepository;

    public DrugService(DrugRepository drugRepository) {
        this.drugRepository = drugRepository;
    }

    public ArrayList<Drug> findDrugs(String search) {
        if (search == null || search.trim().isEmpty()) {
            return findAllDrugs();
        }

        ArrayList<Drug> allDrugs = findAllDrugs();
        ArrayList<Drug> matchingDrugs = new ArrayList<Drug>();
        String searchText = search.toLowerCase(Locale.ROOT);

        for (int i = 0; i < allDrugs.size(); i++) {
            Drug drug = allDrugs.get(i);
            String brand = drug.getBrand().toLowerCase(Locale.ROOT);
            String name = drug.getName().toLowerCase(Locale.ROOT);

            if (brand.contains(searchText) || name.contains(searchText)) {
                matchingDrugs.add(drug);
            }
        }

        return matchingDrugs;
    }

    public Drug findById(String id) {
        if (id == null || id.trim().isEmpty()) {
            throw new ValidationException("Medicine ID is required.");
        }

        Drug drug;
        try {
            drug = drugRepository.findDrugById(id);
        } catch (RuntimeException exception) {
            throw new DatabaseException("Could not read the medicine.");
        }

        if (drug == null) {
            throw new ValidationException("Medicine was not found.");
        }
        return drug;
    }

    private ArrayList<Drug> findAllDrugs() {
        try {
            List<Drug> savedDrugs = drugRepository.findAll();
            ArrayList<Drug> drugs = new ArrayList<Drug>();

            for (int i = 0; i < savedDrugs.size(); i++) {
                drugs.add(savedDrugs.get(i));
            }

            return drugs;
        } catch (RuntimeException exception) {
            throw new DatabaseException("Could not read the medicines.");
        }
    }
}
