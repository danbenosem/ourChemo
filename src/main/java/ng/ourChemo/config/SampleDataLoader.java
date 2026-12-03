package ng.ourChemo.config;

import ng.ourChemo.data.models.Drug;
import ng.ourChemo.data.models.User;
import ng.ourChemo.data.repositories.DrugRepository;
import ng.ourChemo.data.repositories.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.time.LocalDate;

@Component
public class SampleDataLoader implements CommandLineRunner {

    private final DrugRepository drugRepository;
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public SampleDataLoader(DrugRepository drugRepository, UserRepository userRepository,
                            PasswordEncoder passwordEncoder) {
        this.drugRepository = drugRepository;
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public void run(String... args) {
        addSampleUsers();
        addSampleDrugs();
    }

    private void addSampleUsers() {
        if (userRepository.count() > 0) {
            return;
        }

        User firstUser = new User();
        firstUser.setUsername("staff");
        firstUser.setPassword(passwordEncoder.encode("staff123"));
        firstUser.setFullName("Pharmacy Staff");
        userRepository.save(firstUser);

        User secondUser = new User();
        secondUser.setUsername("manager");
        secondUser.setPassword(passwordEncoder.encode("manager123"));
        secondUser.setFullName("Pharmacy Manager");
        userRepository.save(secondUser);
    }

    private void addSampleDrugs() {
        if (drugRepository.count() > 0) {
            return;
        }

        drugRepository.save(createDrug("Paracetamol", "Emzor Paracetamol", "500mg", "Tablet",
                "Emzor", "EMP2026001", 500, 100));
        drugRepository.save(createDrug("Amoxicillin", "Amoxil", "500mg", "Capsule",
                "GSK", "AMX2026002", 1500, 60));
        drugRepository.save(createDrug("Ascorbic Acid", "Vitamin C", "1000mg", "Tablet",
                "Emzor", "VTC2026003", 2000, 80));
        drugRepository.save(createDrug("Ibuprofen", "Brufen", "400mg", "Tablet",
                "Abbott", "IBU2026004", 1200, 50));
        drugRepository.save(createDrug("Cetirizine", "Zyrtec", "10mg", "Tablet",
                "UCB", "CET2026005", 800, 40));
    }

    private Drug createDrug(String name, String brand, String strength, String dosageForm,
                            String manufacturer, String batchNumber, int price, int stockQuantity) {
        Drug drug = new Drug();
        drug.setName(name);
        drug.setBrand(brand);
        drug.setStrength(strength);
        drug.setDosageForm(dosageForm);
        drug.setManufacturer(manufacturer);
        drug.setBatchNumber(batchNumber);
        drug.setManufactureDate(LocalDate.of(2026, 1, 10));
        drug.setExpiryDate(LocalDate.of(2028, 1, 10));
        drug.setPrice(price);
        drug.setStockQuantity(stockQuantity);
        return drug;
    }
}
