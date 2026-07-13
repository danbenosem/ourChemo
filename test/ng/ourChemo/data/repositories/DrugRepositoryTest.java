package ng.ourChemo.data.repositories;

import ng.ourChemo.data.models.Drug;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;

public class DrugRepositoryTest {

    private DrugRepository repository;
    private Drug drug;

    @BeforeEach
    public void setUp() {
        repository = new DrugRepositoryImpl();
        drug = new Drug();
    }

    @Test
    public void testThatDrugCanBeSaved() {
        repository.save(drug);
        assertEquals(1, repository.count());
    }

    @Test
    public void testThatSavedDrugCanBeFoundById() {
        repository.save(drug);

        Drug drug2 = new Drug();
        repository.save(drug2);

        Drug foundDrug = repository.findById(drug.getId());
        Drug foundSecondDrug = repository.findById(drug2.getId());

        assertEquals(drug, foundDrug);
        assertEquals(drug2, foundSecondDrug);
    }

    @Test
    public void testThatItWillThrowAnExceptionIfIncorrectIdIsPassed() {
        assertThrows(IllegalArgumentException.class,
                () -> repository.findById(100));
    }

    @Test
    public void testThatDrugExistsById() {
        repository.save(drug);
        assertTrue(repository.existsById(drug.getId()));
    }

    @Test
    public void testThatItReturnsFalseIfTheDrugDoesNotExistById() {
        assertFalse(repository.existsById(drug.getId()));
    }

    @Test
    public void testThatFindAllReturnsAllSavedDrugs() {
        Drug drug1 = new Drug();
        Drug drug2 = new Drug();

        repository.save(drug1);
        repository.save(drug2);

        ArrayList<Drug> drugs = repository.findAll();

        assertTrue(drugs.contains(drug1));
        assertTrue(drugs.contains(drug2));
    }

    @Test
    public void testThatDrugCanBeDeletedById() {
        repository.save(drug);

        repository.deleteById(drug.getId());

        assertEquals(0, repository.count());
    }

    @Test
    public void testThatDrugCanBeDeleted() {
        repository.save(drug);

        repository.delete(drug);

        assertEquals(0, repository.count());
    }

    @Test
    public void testThatAllDrugsCanBeDeleted() {
        repository.save(drug);

        Drug drug2 = new Drug();
        repository.save(drug2);

        repository.deleteAll();

        assertEquals(0, repository.count());
    }

    @Test
    public void testThatMultipleDrugsCanBeSaved() {
        Drug drug1 = new Drug();
        Drug drug2 = new Drug();

        ArrayList<Drug> drugs = new ArrayList<>();
        drugs.add(drug1);
        drugs.add(drug2);

        repository.saveAll(drugs);

        assertEquals(2, repository.count());
    }
}