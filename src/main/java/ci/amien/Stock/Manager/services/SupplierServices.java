package ci.amien.Stock.Manager.services;

import ci.amien.Stock.Manager.entity.Supplier;
import ci.amien.Stock.Manager.repository.SupplierRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class SupplierServices {

    private final SupplierRepository supplierRepository;

    public SupplierServices(SupplierRepository supplierRepository) {
        this.supplierRepository = supplierRepository;
    }

    public Iterable<Supplier> search(){
        return this.supplierRepository.findAll();
    }

    public Supplier create(Supplier supplier){

        Supplier existing = supplierRepository.findByName(supplier.getName());

        if (existing != null) {
            throw new RuntimeException("Supplier déjà existant");
        }

        return supplierRepository.save(supplier);
    }

    public void delete(Integer id) {

        Supplier supplier = supplierRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Supplier introuvable"));

        supplierRepository.delete(supplier);
    }
}
