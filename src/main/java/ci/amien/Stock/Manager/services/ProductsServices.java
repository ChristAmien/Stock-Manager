package ci.amien.Stock.Manager.services;

import ci.amien.Stock.Manager.DTO.ProductRequestDTO;
import ci.amien.Stock.Manager.DTO.ProductResponseDTO;
import ci.amien.Stock.Manager.entity.Category;
import ci.amien.Stock.Manager.entity.Products;
import ci.amien.Stock.Manager.entity.Supplier;
import ci.amien.Stock.Manager.repository.CategoryRepository;
import ci.amien.Stock.Manager.repository.ProductsRepository;
import ci.amien.Stock.Manager.repository.SupplierRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
public class ProductsServices {

    private final ProductsRepository productsRepository;
    private final CategoryRepository categoryRepository;
    private final SupplierRepository supplierRepository;


    public ProductsServices(ProductsRepository productsRepository, CategoryRepository categoryRepository, SupplierRepository supplierRepository) {
        this.productsRepository = productsRepository;
        this.categoryRepository = categoryRepository;
        this.supplierRepository = supplierRepository;
    }

    //Fonction without DTO
    /*public Products create(Products products){
        Products productsInDB = this.productsRepository.findByName(products.getName());

        if (productsInDB != null ){
            throw new RuntimeException("Le produit existe déjà");
        }
        return productsRepository.save(products);
    }*/

    //fonction with DTO
    public Products create(ProductRequestDTO dto) {

        Products existing = productsRepository.findByName(dto.getName());
        if(existing != null){
            throw new RuntimeException(("Produit déjà existant"));
        }

        Category category = categoryRepository.findById(dto.getCategoryId())
                .orElseThrow(() -> new RuntimeException("Category not found"));

        Supplier supplier = supplierRepository.findById(dto.getSupplierId())
                .orElseThrow(() -> new RuntimeException("Supplier not found"));

        Products product = new Products();

        product.setName(dto.getName());
        product.setReference(dto.getReference());
        product.setDescription(dto.getDescription());
        product.setPurchasePrice(dto.getPurchasePrice());
        product.setSellingPrice(dto.getSellingPrice());
        product.setQuantity(dto.getQuantity());
        product.setMinimumStock(dto.getMinimumStock());

        product.setCategory(category);
        product.setSupplier(supplier);

        return productsRepository.save(product);
    }

    public ProductResponseDTO toDTO(Products product){

        return ProductResponseDTO.builder()
                .id(product.getId())
                .name(product.getName())
                .reference(product.getReference())
                .description(product.getDescription())
                .purchasePrice(product.getPurchasePrice())
                .sellingPrice(product.getSellingPrice())
                .quantity(product.getQuantity())
                .minimumStock(product.getMinimumStock())
                .active(product.getActive())
                .createdAt(product.getCreatedAt())
                .categoryName(product.getCategory().getName())
                .supplierName(product.getSupplier().getName())
                .build();
    }

    public List<ProductResponseDTO> search(){
        return productsRepository.findAll()
                .stream()
                .map(this::toDTO)
                .toList();
    }

    //Rechercher un produit à partir de son nom
    public ProductResponseDTO reads (Integer id){
        Products products =this.productsRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Produit introuvable"));

        return toDTO(products);
    }


    public List<ProductResponseDTO> readsByNameContaining (String name){
        return this.productsRepository.findByNameContainingIgnoreCase(name)
                .stream()
                .map(this::toDTO)
                .toList();
    }

    public Products update(Integer id,ProductRequestDTO dto) {

        Products product = productsRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Produit introuvable"));

        Category category = categoryRepository.findById(dto.getCategoryId())
                .orElseThrow(() -> new RuntimeException("Category not found"));

        Supplier supplier = supplierRepository.findById(dto.getSupplierId())
                .orElseThrow(() -> new RuntimeException("Supplier not found"));

        product.setName(dto.getName());
        product.setReference(dto.getReference());
        product.setDescription(dto.getDescription());
        product.setPurchasePrice(dto.getPurchasePrice());
        product.setSellingPrice(dto.getSellingPrice());
        product.setQuantity(dto.getQuantity());
        product.setMinimumStock(dto.getMinimumStock());
        product.setCategory(category);
        product.setSupplier(supplier);

        return productsRepository.save(product);
    }


    public void delete(Integer id) {
        //exception au cas où on ne trouve pas le produits indiquer
        Products productsExisting = productsRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Produit not found"));
        productsExisting.setActive(false);
        productsRepository.save(productsExisting);
    }

    //Ajout Page pour les retours de produits en partie
    public Page<ProductResponseDTO> search(int page, int size, String sortBy){

        Pageable pageable = PageRequest.of(
                page,
                size,
                Sort.by(sortBy).ascending()
        );

        return productsRepository
                .findAll(pageable)
                .map(this::toDTO);
    }
}
