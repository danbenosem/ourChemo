package ng.ourchemo.services;

import ng.ourchemo.dto.CreateSaleRequest;
import ng.ourchemo.exception.ValidationException;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.fail;

public class SalesServiceTest {

    @Test
    public void testThatSaleNeedsARequest() {
        SalesService salesService = new SalesService(null, null, null);

        try {
            salesService.createSale(null);
            fail("Expected a validation exception.");
        } catch (ValidationException exception) {
            assertEquals("A user and at least one medicine are required.", exception.getMessage());
        }
    }

    @Test
    public void testThatSaleNeedsAtLeastOneMedicine() {
        SalesService salesService = new SalesService(null, null, null);
        CreateSaleRequest request = new CreateSaleRequest();
        request.setUserId("user-1");

        try {
            salesService.createSale(request);
            fail("Expected a validation exception.");
        } catch (ValidationException exception) {
            assertEquals("A user and at least one medicine are required.", exception.getMessage());
        }
    }
}
