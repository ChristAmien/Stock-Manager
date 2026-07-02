package ci.amien.Stock.Manager.repository;

import ci.amien.Stock.Manager.entity.Category;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface CategoryRepository extends CrudRepository<Category, Integer> {

    Category findByName(String name);

    Optional<Category> findById(Integer id);
}
