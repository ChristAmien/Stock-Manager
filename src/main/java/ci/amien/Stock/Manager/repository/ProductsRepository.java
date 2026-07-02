package ci.amien.Stock.Manager.repository;

import ci.amien.Stock.Manager.entity.Products;
import org.springframework.data.repository.CrudRepository;

import java.util.List;

public interface ProductsRepository extends CrudRepository<Products,Integer> {
    Products findByName(String name);
    List<Products> findAll();
}
