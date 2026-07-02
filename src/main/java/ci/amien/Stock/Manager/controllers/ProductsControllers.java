package ci.amien.Stock.Manager.controllers;

import ci.amien.Stock.Manager.entity.Products;
import ci.amien.Stock.Manager.services.ProductsServices;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import static org.springframework.http.HttpStatus.CREATED;
import static org.springframework.http.HttpStatus.OK;
import static org.springframework.http.MediaType.APPLICATION_JSON_VALUE;

@RestController
@RequestMapping(path = "products")
public class ProductsControllers {
    private ProductsServices productsServices;
    public ProductsControllers (ProductsServices productsServices){
        this.productsServices = productsServices;
    }

    @ResponseStatus(value = CREATED)
    @PostMapping(consumes = APPLICATION_JSON_VALUE)
    public void create(@RequestBody Products products){
        this.productsServices.create(products);
    }

    //recherche à partir d'un nom
    @ResponseStatus(value = OK)
    @GetMapping(path = "{name}")
    public Products reads(@PathVariable String name){
        return this.productsServices.reads(name);
    }

    //recherche de tous les produits

    @GetMapping
    public List<Products> search() {
        return productsServices.search();
    }
}
