package ng.ourchemo.services;

import ng.ourchemo.data.models.Drug;
import ng.ourchemo.data.models.Sale;
import ng.ourchemo.data.models.SaleItem;
import ng.ourchemo.data.models.User;
import ng.ourchemo.data.repositories.DispensedDrugsRepository;
import ng.ourchemo.data.repositories.DrugRepository;
import ng.ourchemo.data.repositories.UserRepository;
import ng.ourchemo.dto.CreateSaleRequest;
import ng.ourchemo.dto.SaleItemRequest;
import ng.ourchemo.exception.AuthenticationException;
import ng.ourchemo.exception.DatabaseException;
import ng.ourchemo.exception.InsufficientStockException;
import ng.ourchemo.exception.ValidationException;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
public class SalesService {

    private DrugRepository drugRepository;
    private UserRepository userRepository;
    private DispensedDrugsRepository salesRepository;

    public SalesService(DrugRepository drugRepository, UserRepository userRepository,
                        DispensedDrugsRepository salesRepository) {
        this.drugRepository = drugRepository;
        this.userRepository = userRepository;
        this.salesRepository = salesRepository;
    }

    public Sale createSale(CreateSaleRequest request) {
        if (request == null || request.getUserId() == null || request.getItems() == null || request.getItems().isEmpty()) {
            throw new ValidationException("A user and at least one medicine are required.");
        }

        User user = findUserById(request.getUserId());
        if (user == null) {
            throw new AuthenticationException("The user who processed the sale was not found.");
        }

        Sale sale = new Sale();
        sale.setProcessedByUserId(user.getId());
        sale.setProcessedByUsername(user.getUsername());
        sale.setDateTime(LocalDateTime.now());

        ArrayList<Drug> drugsToUpdate = new ArrayList<Drug>();
        ArrayList<SaleItem> saleItems = new ArrayList<SaleItem>();
        int totalPrice = 0;

        for (int i = 0; i < request.getItems().size(); i++) {
            SaleItemRequest itemRequest = request.getItems().get(i);
            if (itemRequest == null || itemRequest.getDrugId() == null || itemRequest.getQuantity() <= 0) {
                throw new ValidationException("Each medicine needs an ID and a quantity greater than zero.");
            }

            for (int j = 0; j < i; j++) {
                SaleItemRequest earlierItem = request.getItems().get(j);
                if (earlierItem.getDrugId().equals(itemRequest.getDrugId())) {
                    throw new ValidationException("Add each medicine once per sale.");
                }
            }

            Drug drug = findDrugById(itemRequest.getDrugId());
            if (drug == null) {
                throw new ValidationException("Medicine was not found: " + itemRequest.getDrugId());
            }
            if (drug.getStockQuantity() < itemRequest.getQuantity()) {
                throw new InsufficientStockException("Insufficient stock. Available: " + drug.getStockQuantity()
                        + ". Requested: " + itemRequest.getQuantity());
            }

            int lineTotal = drug.getPrice() * itemRequest.getQuantity();
            SaleItem saleItem = new SaleItem();
            saleItem.setDrugId(drug.getId());
            saleItem.setBrand(drug.getBrand());
            saleItem.setGenericName(drug.getName());
            saleItem.setQuantity(itemRequest.getQuantity());
            saleItem.setSellingPrice(drug.getPrice());
            saleItem.setLineTotal(lineTotal);
            saleItems.add(saleItem);
            drugsToUpdate.add(drug);
            totalPrice += lineTotal;
        }

        for (int i = 0; i < drugsToUpdate.size(); i++) {
            Drug drug = drugsToUpdate.get(i);
            SaleItemRequest itemRequest = request.getItems().get(i);
            drug.setStockQuantity(drug.getStockQuantity() - itemRequest.getQuantity());
            saveDrug(drug);
        }

        sale.setItems(saleItems);
        sale.setTotalPrice(totalPrice);
        return saveSale(sale);
    }

    public ArrayList<Sale> findAllSales() {
        try {
            List<Sale> savedSales = salesRepository.findAll();
            ArrayList<Sale> sales = new ArrayList<Sale>();

            for (int i = 0; i < savedSales.size(); i++) {
                sales.add(savedSales.get(i));
            }

            return sales;
        } catch (RuntimeException exception) {
            throw new DatabaseException("Could not read the sales.");
        }
    }

    private User findUserById(String id) {
        try {
            return userRepository.findUserById(id);
        } catch (RuntimeException exception) {
            throw new DatabaseException("Could not read the user account.");
        }
    }

    private Drug findDrugById(String id) {
        try {
            return drugRepository.findDrugById(id);
        } catch (RuntimeException exception) {
            throw new DatabaseException("Could not read the medicine.");
        }
    }

    private void saveDrug(Drug drug) {
        try {
            drugRepository.save(drug);
        } catch (RuntimeException exception) {
            throw new DatabaseException("Could not update the medicine stock.");
        }
    }

    private Sale saveSale(Sale sale) {
        try {
            return salesRepository.save(sale);
        } catch (RuntimeException exception) {
            throw new DatabaseException("Could not save the sale.");
        }
    }
}
