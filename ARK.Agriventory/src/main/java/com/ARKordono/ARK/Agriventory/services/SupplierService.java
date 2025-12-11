package com.project.service.supplier;

import com.project.dto.supplier.SupplierCreateDTO;
import com.project.dto.supplier.SupplierDTO;

import java.util.List;

public interface SupplierService {
    SupplierDTO createSupplier(SupplierCreateDTO dto);
    SupplierDTO getSupplier(Long id);
    List<SupplierDTO> getAllSuppliers();
    SupplierDTO updateSupplier(Long id, SupplierCreateDTO dto);
    void deleteSupplier(Long id);
}
