package ng.ourchemo.data.repositories;

import ng.ourchemo.data.models.Sale;

import java.util.ArrayList;

public interface DispensedDrugsRepository {

    Sale save(Sale sale);

    ArrayList<Sale> findAll();
}
