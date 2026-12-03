package ng.ourChemo.services;

import ng.ourChemo.data.models.Drug;
import ng.ourChemo.data.repositories.DrugRepository;
import ng.ourChemo.exception.MedicineNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DrugService {

    private final DrugRepository drugRepository;

    public DrugService(DrugRepository drugRepository) {
        this.drugRepository = drugRepository;
    }

    public List<Drug> findDrugs(String search) {
        if (search == null || search.trim().isEmpty()) {
            return drugRepository.findAll();
        }
        return drugRepository.findByBrandContainingIgnoreCaseOrNameContainingIgnoreCase(search, search);
    }

    public Drug findById(String id) {
        Drug drug = drugRepository.findById(id).orElse(null);
        if (drug == null) {
            throw new MedicineNotFoundException("Medicine was not found.");
        }
        return drug;
    }
}
