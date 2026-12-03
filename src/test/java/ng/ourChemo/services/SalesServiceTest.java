package ng.ourChemo.services;

import ng.ourChemo.data.models.Drug;
import ng.ourChemo.data.models.Sale;
import ng.ourChemo.data.models.User;
import ng.ourChemo.data.repositories.DispensedDrugsRepository;
import ng.ourChemo.data.repositories.DrugRepository;
import ng.ourChemo.data.repositories.UserRepository;
import ng.ourChemo.dto.CreateSaleRequest;
import ng.ourChemo.dto.SaleItemRequest;
import ng.ourChemo.exception.InsufficientStockException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;

import java.util.ArrayList;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.fail;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

public class SalesServiceTest {

    private DrugRepository drugRepository;
    private UserRepository userRepository;
    private DispensedDrugsRepository salesRepository;
    private SalesService salesService;
    private Drug drug;
    private User user;

    @BeforeEach
    public void setUp() {
        drugRepository = mock(DrugRepository.class);
        userRepository = mock(UserRepository.class);
        salesRepository = mock(DispensedDrugsRepository.class);
        salesService = new SalesService(drugRepository, userRepository, salesRepository);

        drug = new Drug();
        drug.setId("drug-1");
        drug.setName("Paracetamol");
        drug.setBrand("Emzor Paracetamol");
        drug.setPrice(500);
        drug.setStockQuantity(10);

        user = new User();
        user.setId("user-1");
        user.setUsername("staff");
    }

    @Test
    public void testThatSaleRecordsTotalAndReducesStock() {
        when(userRepository.findById("user-1")).thenReturn(Optional.of(user));
        when(drugRepository.findById("drug-1")).thenReturn(Optional.of(drug));
        CreateSaleRequest request = createRequest(3);
        salesService.createSale(request);

        ArgumentCaptor<Sale> saleCaptor = ArgumentCaptor.forClass(Sale.class);
        verify(salesRepository).save(saleCaptor.capture());
        Sale sale = saleCaptor.getValue();

        assertEquals(1500, sale.getTotalPrice());
        assertEquals(1, sale.getItems().size());
        assertEquals(500, sale.getItems().get(0).getSellingPrice());
        assertEquals(1500, sale.getItems().get(0).getLineTotal());
        assertEquals(7, drug.getStockQuantity());
        assertNotNull(sale.getDateTime());
        verify(drugRepository).save(drug);
        verify(salesRepository).save(sale);
    }

    @Test
    public void testThatInsufficientStockDoesNotUpdateStockOrSaveSale() {
        when(userRepository.findById("user-1")).thenReturn(Optional.of(user));
        when(drugRepository.findById("drug-1")).thenReturn(Optional.of(drug));

        try {
            salesService.createSale(createRequest(11));
            fail("Expected an insufficient stock exception.");
        } catch (InsufficientStockException exception) {
            assertTrue(exception.getMessage().contains("Available: 10"));
            assertTrue(exception.getMessage().contains("Requested: 11"));
        }

        assertEquals(10, drug.getStockQuantity());
        verify(drugRepository, never()).save(drug);
        verify(salesRepository, never()).save(any(Sale.class));
    }

    @Test
    public void testThatSaleKeepsThePriceUsedAtTheTimeOfSale() {
        when(userRepository.findById("user-1")).thenReturn(Optional.of(user));
        when(drugRepository.findById("drug-1")).thenReturn(Optional.of(drug));
        salesService.createSale(createRequest(2));
        drug.setPrice(700);

        ArgumentCaptor<Sale> saleCaptor = ArgumentCaptor.forClass(Sale.class);
        verify(salesRepository).save(saleCaptor.capture());
        assertEquals(500, saleCaptor.getValue().getItems().get(0).getSellingPrice());
        assertEquals(1000, saleCaptor.getValue().getTotalPrice());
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
