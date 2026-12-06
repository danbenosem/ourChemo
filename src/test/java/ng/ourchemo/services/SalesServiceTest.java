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
import ng.ourchemo.exception.InsufficientStockException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.fail;

public class SalesServiceTest {

    private InMemoryDrugRepository drugRepository;
    private InMemoryUserRepository userRepository;
    private InMemoryDispensedDrugsRepository salesRepository;
    private SalesService salesService;
    private Drug drug;
    private User user;

    @BeforeEach
    public void setUp() {
        drugRepository = new InMemoryDrugRepository();
        userRepository = new InMemoryUserRepository();
        salesRepository = new InMemoryDispensedDrugsRepository();
        salesService = new SalesService(drugRepository, userRepository, salesRepository);

        drug = new Drug();
        drug.setId("drug-1");
        drug.setName("Paracetamol");
        drug.setBrand("Emzor Paracetamol");
        drug.setPrice(500);
        drug.setStockQuantity(10);
        drugRepository.save(drug);

        user = new User();
        user.setId("user-1");
        user.setUsername("staff");
        userRepository.save(user);
    }

    @Test
    public void testThatSaleRecordsTotalAndReducesStock() {
        salesService.createSale(createRequest(3));

        Sale sale = salesRepository.findAll().get(0);
        SaleItem item = sale.getItems().get(0);

        assertEquals(1500, sale.getTotalPrice());
        assertEquals(1, sale.getItems().size());
        assertEquals(500, item.getSellingPrice());
        assertEquals(1500, item.getLineTotal());
        assertEquals(7, drugRepository.findById("drug-1").getStockQuantity());
        assertNotNull(sale.getDateTime());
    }

    @Test
    public void testThatInsufficientStockDoesNotUpdateStockOrSaveSale() {
        try {
            salesService.createSale(createRequest(11));
            fail("Expected an insufficient stock exception.");
        } catch (InsufficientStockException exception) {
            assertTrue(exception.getMessage().contains("Available: 10"));
            assertTrue(exception.getMessage().contains("Requested: 11"));
        }

        assertEquals(10, drugRepository.findById("drug-1").getStockQuantity());
        assertEquals(0, salesRepository.findAll().size());
    }

    @Test
    public void testThatSaleKeepsThePriceUsedAtTheTimeOfSale() {
        salesService.createSale(createRequest(2));
        drug.setPrice(700);

        Sale sale = salesRepository.findAll().get(0);
        assertEquals(500, sale.getItems().get(0).getSellingPrice());
        assertEquals(1000, sale.getTotalPrice());
    }

    private CreateSaleRequest createRequest(int quantity) {
        SaleItemRequest itemRequest = new SaleItemRequest();
        itemRequest.setDrugId("drug-1");
        itemRequest.setQuantity(quantity);

        ArrayList<SaleItemRequest> items = new ArrayList<SaleItemRequest>();
        items.add(itemRequest);

        CreateSaleRequest request = new CreateSaleRequest();
        request.setUserId("user-1");
        request.setItems(items);
        return request;
    }
}

class InMemoryDrugRepository implements DrugRepository {

    private ArrayList<Drug> drugs = new ArrayList<Drug>();

    @Override
    public Drug save(Drug drug) {
        for (int i = 0; i < drugs.size(); i++) {
            if (drugs.get(i).getId().equals(drug.getId())) {
                drugs.set(i, drug);
                return drug;
            }
        }

        drugs.add(drug);
        return drug;
    }

    @Override
    public long count() {
        return drugs.size();
    }

    @Override
    public Drug findById(String id) {
        for (int i = 0; i < drugs.size(); i++) {
            if (drugs.get(i).getId().equals(id)) {
                return drugs.get(i);
            }
        }
        return null;
    }

    @Override
    public ArrayList<Drug> findAll() {
        return new ArrayList<Drug>(drugs);
    }
}

class InMemoryUserRepository implements UserRepository {

    private ArrayList<User> users = new ArrayList<User>();

    @Override
    public User save(User user) {
        users.add(user);
        return user;
    }

    @Override
    public long count() {
        return users.size();
    }

    @Override
    public User findById(String id) {
        for (int i = 0; i < users.size(); i++) {
            if (users.get(i).getId().equals(id)) {
                return users.get(i);
            }
        }
        return null;
    }

    @Override
    public User findByUsername(String username) {
        for (int i = 0; i < users.size(); i++) {
            if (users.get(i).getUsername().equals(username)) {
                return users.get(i);
            }
        }
        return null;
    }
}

class InMemoryDispensedDrugsRepository implements DispensedDrugsRepository {

    private ArrayList<Sale> sales = new ArrayList<Sale>();

    @Override
    public Sale save(Sale sale) {
        sale.setId("sale-" + (sales.size() + 1));
        sales.add(sale);
        return sale;
    }

    @Override
    public ArrayList<Sale> findAll() {
        return new ArrayList<Sale>(sales);
    }
}
