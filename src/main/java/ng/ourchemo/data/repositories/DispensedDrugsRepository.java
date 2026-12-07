package ng.ourchemo.data.repositories;

import ng.ourchemo.data.models.Sale;

import java.util.List;

public interface DispensedDrugsRepository {

    Sale save(Sale sale);

    List<Sale> findAll();
}
