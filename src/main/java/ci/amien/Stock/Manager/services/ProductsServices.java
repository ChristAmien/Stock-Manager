package ci.amien.Stock.Manager.services;

import ci.amien.Stock.Manager.entity.Products;
import ci.amien.Stock.Manager.repository.ProductsRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;


@Service
public class ProductsServices {

    private final ProductsRepository productsRepository;

    public ProductsServices(ProductsRepository productsRepository) {
        this.productsRepository = productsRepository;
    }

    public Products create(Products products){
        Products productsInDB = this.productsRepository.findByName(products.getName());

        if (productsInDB != null ){
            throw new RuntimeException("Le produit existe déjà");
        }

        return productsRepository.save(products);
    }

    //Recuperer list des produits dans le stock
    public List<Products> search(){
        return this.productsRepository.findAll();
    }

    //Rechercher un produit à partir de son nom
    public Optional<Products> reads (Integer id){
        return this.productsRepository.findById(id);
    }

    public List<Products> readsByNameContaining (String name){
        return this.productsRepository.findByNameContainingIgnoreCase(name);
    }

    public Products update(Integer id, Products products) {

        //exception au cas où on ne trouve pas le produits indiquer
        Products productsExisting = productsRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Produit not found"));

        productsExisting.setName(products.getName());
        productsExisting.setPurchasePrice(products.getPurchasePrice());
        productsExisting.setSellingPrice(products.getSellingPrice());
        productsExisting.setDescription(products.getDescription());
        productsExisting.setReference(products.getReference());
        productsExisting.setCategory(products.getCategory());

        return productsRepository.save(productsExisting);
    }

    public void delete(Integer id) {
        //exception au cas où on ne trouve pas le produits indiquer
        Products productsExisting = productsRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Produit not found"));

        productsExisting.setActive(false);

        productsRepository.save(productsExisting);
    }
}
