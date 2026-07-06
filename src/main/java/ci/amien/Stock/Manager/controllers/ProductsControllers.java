package ci.amien.Stock.Manager.controllers;

import ci.amien.Stock.Manager.DTO.ProductRequestDTO;
import ci.amien.Stock.Manager.DTO.ProductResponseDTO;
import ci.amien.Stock.Manager.entity.Products;
import ci.amien.Stock.Manager.services.ProductsServices;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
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
    public void create(@RequestBody ProductRequestDTO productRequestDTO){
        this.productsServices.create(productRequestDTO);
    }

    //recherche à partir d'un nom
    @ResponseStatus(value = OK)
    @GetMapping(path = "{id}")
    public ProductResponseDTO reads(@PathVariable Integer id){
        return this.productsServices.reads(id);
    }

    //recherche de tous les produits
    @GetMapping
    public List<ProductResponseDTO> search() {
        return productsServices.search();
    }

    //recherche à partir du contenus
    @GetMapping(path = "search" )
    public List<ProductResponseDTO> readsByNameContaining(@RequestParam String name){
        return this.productsServices.readsByNameContaining(name);
    }

    //mettre un produits à jour en utilisant son {id}
    @PutMapping(path = "{id}")
    public Products update(@PathVariable Integer id, @RequestBody ProductRequestDTO dto){
        return this.productsServices.update(id, dto);
    }

    //Supprimer un produits de la liste des produits en utilisant son Id
    @DeleteMapping(path = "{id}")
    public void delete(@PathVariable Integer id){
        this.productsServices.delete(id);
    }

    @GetMapping(path = "page")
    public Page<ProductResponseDTO> search(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size,
            @RequestParam(defaultValue = "id") String sortBy
    ) {
        return productsServices.search(page, size, sortBy);
    }
}
