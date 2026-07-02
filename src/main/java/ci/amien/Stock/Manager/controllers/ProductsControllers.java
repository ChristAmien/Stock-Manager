package ci.amien.Stock.Manager.controllers;

import ci.amien.Stock.Manager.entity.Products;
import ci.amien.Stock.Manager.services.ProductsServices;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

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
    @GetMapping(path = "{id}")
    public Optional<Products> reads(@PathVariable Integer id){
        return this.productsServices.reads(id);
    }

    //recherche de tous les produits
    @GetMapping
    public List<Products> search() {
        return productsServices.search();
    }

    //recherche à partir du contenus
    @GetMapping(path = "search" )
    public List<Products> readsByNameContaining(@RequestParam String name){
        return this.productsServices.readsByNameContaining(name);
    }

    //mettre un produits à jour en utilisant son {id}
    @PutMapping(path = "{id}")
    public Products update(@PathVariable Integer id, @RequestBody Products products){
        return this.productsServices.update(id, products);
    }

    //Supprimer un produits de la liste des produits en utilisant son Id
    @DeleteMapping(path = "{id}")
    public void delete(@PathVariable Integer id){
        this.productsServices.delete(id);
    }
}
