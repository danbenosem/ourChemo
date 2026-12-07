package ng.ourchemo.services;

import ng.ourchemo.exception.ValidationException;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.fail;

public class DrugServiceTest {

    @Test
    public void testThatMedicineIdIsRequired() {
        DrugService drugService = new DrugService(null);

        try {
            drugService.findById(null);
            fail("Expected a validation exception.");
        } catch (ValidationException exception) {
            assertEquals("Medicine ID is required.", exception.getMessage());
        }
    }
}
