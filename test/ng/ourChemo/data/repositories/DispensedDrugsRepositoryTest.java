package ng.ourChemo.data.repositories;

import ng.ourChemo.data.models.DispensedDrug;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;

public class DispensedDrugsRepositoryTest {

    private DispensedDrugsRepository repository;
    private DispensedDrug dispensedDrug;

    @BeforeEach
    public void setUp() {
        repository = new DispensedDrugsRepositoryImpl();
        dispensedDrug = new DispensedDrug();
    }

    @Test
    public void testThatDispensedDrugCanBeSaved() {
        repository.save(dispensedDrug);
        assertEquals(1, repository.count());
    }

    @Test
    public void testThatSavedDispensedDrugCanBeFoundById() {
        repository.save(dispensedDrug);

        DispensedDrug dispensedDrug2 = new DispensedDrug();
        repository.save(dispensedDrug2);

        DispensedDrug foundDrug = repository.findById(dispensedDrug.getId());
        DispensedDrug foundSecondDrug = repository.findById(dispensedDrug2.getId());

        assertEquals(dispensedDrug, foundDrug);
        assertEquals(dispensedDrug2, foundSecondDrug);
    }

    @Test
    public void testThatItWillThrowAnExceptionIfIncorrectIdIsPassed() {
        assertThrows(IllegalArgumentException.class,
                () -> repository.findById(100));
    }

    @Test
    public void testThatDispensedDrugExistsById() {
        repository.save(dispensedDrug);

        assertTrue(repository.existsById(dispensedDrug.getId()));
    }

    @Test
    public void testThatItReturnsFalseIfTheDispensedDrugDoesNotExistById() {
        assertFalse(repository.existsById(dispensedDrug.getId()));
    }

    @Test
    public void testThatFindAllReturnsAllSavedDispensedDrugs() {
        DispensedDrug drug1 = new DispensedDrug();
        DispensedDrug drug2 = new DispensedDrug();

        repository.save(drug1);
        repository.save(drug2);

        ArrayList<DispensedDrug> drugs = repository.findAll();

        assertTrue(drugs.contains(drug1));
        assertTrue(drugs.contains(drug2));
    }

    @Test
    public void testThatDispensedDrugCanBeDeletedById() {
        repository.save(dispensedDrug);

        repository.deleteById(dispensedDrug.getId());

        assertEquals(0, repository.count());
    }

    @Test
    public void testThatDispensedDrugCanBeDeleted() {
        repository.save(dispensedDrug);

        repository.delete(dispensedDrug);

        assertEquals(0, repository.count());
    }

    @Test
    public void testThatAllDispensedDrugsCanBeDeleted() {
        repository.save(dispensedDrug);

        DispensedDrug drug2 = new DispensedDrug();
        repository.save(drug2);

        repository.deleteAll();

        assertEquals(0, repository.count());
    }

    @Test
    public void testThatMultipleDispensedDrugsCanBeSaved() {
        DispensedDrug drug1 = new DispensedDrug();
        DispensedDrug drug2 = new DispensedDrug();

        ArrayList<DispensedDrug> drugs = new ArrayList<>();
        drugs.add(drug1);
        drugs.add(drug2);

        repository.saveAll(drugs);

        assertEquals(2, repository.count());
    }
}