package ng.ourchemo.services;

import ng.ourchemo.exception.ValidationException;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class DrugServiceTest {

    @Test
    public void testThatMedicineIdIsRequired() {
        DrugService drugService = new DrugService(null);
        String message = "";

        try {
            drugService.findById(null);
        } catch (ValidationException exception) {
            message = exception.getMessage();
        }

        assertEquals("Medicine ID is required.", message);
    }
}
