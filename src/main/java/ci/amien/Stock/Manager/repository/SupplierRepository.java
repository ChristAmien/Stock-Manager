package ci.amien.Stock.Manager.repository;

import ci.amien.Stock.Manager.entity.Supplier;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SupplierRepository extends CrudRepository<Supplier, Integer> {
    Iterable<Supplier> findAll();

    Supplier findByName(String name);
}
