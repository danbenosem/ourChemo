package ng.ourchemo.services;

import ng.ourchemo.dto.CreateSaleRequest;
import ng.ourchemo.exception.ValidationException;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class SalesServiceTest {

    @Test
    public void testThatSaleNeedsARequest() {
        SalesService salesService = new SalesService(null, null, null);
        String message = "";

        try {
            salesService.createSale(null);
        } catch (ValidationException exception) {
            message = exception.getMessage();
        }

        assertEquals("A user and at least one medicine are required.", message);
    }

    @Test
    public void testThatSaleNeedsAtLeastOneMedicine() {
        SalesService salesService = new SalesService(null, null, null);
        CreateSaleRequest request = new CreateSaleRequest();
        request.setUserId("user-1");
        String message = "";

        try {
            salesService.createSale(request);
        } catch (ValidationException exception) {
            message = exception.getMessage();
        }

        assertEquals("A user and at least one medicine are required.", message);
    }
}
