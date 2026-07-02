package ci.amien.Stock.Manager.controllers;

import ci.amien.Stock.Manager.entity.Category;
import ci.amien.Stock.Manager.services.CategoryServices;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

import static org.springframework.http.MediaType.APPLICATION_JSON_VALUE;

@RestController
@RequestMapping(path = "category")
public class CategoryControllers {

    private CategoryServices categoryServices ;

    public CategoryControllers(CategoryServices categoryServices) {
        this.categoryServices = categoryServices;
    }

    @PostMapping(consumes = APPLICATION_JSON_VALUE)
    @ResponseStatus(value = HttpStatus.CREATED)
    public Category create(@RequestBody Category category){
        return this.categoryServices.create(category);
    }

    @GetMapping
    public Iterable<Category> search(){
        return this.categoryServices.search();
    }

    @GetMapping(path = "{id}")
    public Optional<Category> reads(@PathVariable Integer id){
        return this.categoryServices.reads(id);
    }

}
