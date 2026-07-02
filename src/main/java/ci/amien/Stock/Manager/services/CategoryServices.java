package ci.amien.Stock.Manager.services;

import ci.amien.Stock.Manager.entity.Category;
import ci.amien.Stock.Manager.repository.CategoryRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CategoryServices {

    private final CategoryRepository categoryRepository ;

    public CategoryServices(CategoryRepository categoryRepository) {
        this.categoryRepository = categoryRepository;
    }

    //creation de category dans la Base de donnée
    public Category create(Category category){
        Category categoryInDB = this.categoryRepository.findByName(category.getName());

        if (categoryInDB != null){
            throw new  RuntimeException("La categories existe déjà");
        }
        return categoryRepository.save(category);
    }

    //recherche de toute les category

    public Iterable<Category> search() {
        return this.categoryRepository.findAll();
    }

    //recherche à partir du nom
    public Optional<Category> reads(Integer id) {
        return this.categoryRepository.findById(id);
    }
}
