package ci.amien.Stock.Manager.controllers;

import ci.amien.Stock.Manager.entity.Supplier;
import ci.amien.Stock.Manager.services.SupplierServices;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import static org.springframework.http.MediaType.APPLICATION_JSON_VALUE;

@RestController
@RequestMapping(path = "supplier")
public class SupplierControllers {
    private SupplierServices supplierServices;

    public SupplierControllers(SupplierServices supplierServices) {
        this.supplierServices = supplierServices;
    }

    @PostMapping(produces = APPLICATION_JSON_VALUE)
    @ResponseStatus(value = HttpStatus.CREATED)
    public void create(@RequestBody Supplier supplier){
        this.supplierServices.create(supplier);
    }

    @GetMapping
    public Iterable<Supplier> search(){
        return this.supplierServices.search();
    }

    @DeleteMapping(path = "{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Integer id){
        supplierServices.delete(id);
    }
}
