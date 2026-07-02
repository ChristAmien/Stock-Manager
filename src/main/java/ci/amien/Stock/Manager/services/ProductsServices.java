package ci.amien.Stock.Manager.services;

import ci.amien.Stock.Manager.entity.Products;
import ci.amien.Stock.Manager.repository.ProductsRepository;
import org.springframework.stereotype.Service;

import java.util.List;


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
    public Products reads (String name){
        return this.productsRepository.findByName(name);
    }

}
