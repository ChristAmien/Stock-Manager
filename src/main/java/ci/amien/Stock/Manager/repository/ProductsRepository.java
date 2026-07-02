package ci.amien.Stock.Manager.repository;

import ci.amien.Stock.Manager.entity.Products;
import org.springframework.data.repository.CrudRepository;

import java.util.List;
import java.util.Optional;

public interface ProductsRepository extends CrudRepository<Products,Integer> {
    Products findByName(String name);

    Optional<Products> findById(Integer id);
    Products findByNameContaining(String name);
    List<Products> findAll();

    List<Products> findByNameContainingIgnoreCase(String name);
}
