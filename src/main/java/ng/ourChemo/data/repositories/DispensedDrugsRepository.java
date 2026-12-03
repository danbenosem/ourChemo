package ng.ourChemo.data.repositories;

import ng.ourChemo.data.models.Sale;

import java.util.ArrayList;

public interface DispensedDrugsRepository {

    Sale save(Sale sale);

    ArrayList<Sale> findAll();
}
