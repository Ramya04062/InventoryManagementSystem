package org.example.Service;

import org.example.Entity.Supplier;
import org.example.Repository.SupplierRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class SupplierService {

    private final SupplierRepository supplierRepository;

    public SupplierService(SupplierRepository supplierRepository) {
        this.supplierRepository = supplierRepository;
    }

    public List<Supplier> getAllSuppliers() {
        return supplierRepository.findAll();
    }

    public void saveSupplier(Supplier supplier) {
        if (supplier.getSupplierId() == null) {
            supplier.setCreatedAt(LocalDateTime.now());
            supplier.setActive(true);
        }
        supplier.setUpdatedAt(LocalDateTime.now());
        supplierRepository.save(supplier);
    }

    public Supplier getSupplierById(Long id) {
        return supplierRepository.findById(id).orElse(null);
    }

    public void deleteSupplier(Long supplierId) {
        supplierRepository.deleteById(supplierId);
        // Or implement soft delete by setting active = false
    }
}
