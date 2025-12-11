package com.project.service.supplier;

import com.project.dto.supplier.SupplierCreateDTO;
import com.project.dto.supplier.SupplierDTO;
import com.project.entity.Supplier;
import com.project.mapper.SupplierMapper;
import com.project.repository.SupplierRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class SupplierServiceImpl implements SupplierService {

    private final SupplierRepository repo;

    @Override
    public SupplierDTO createSupplier(SupplierCreateDTO dto) {
        return SupplierMapper.toDTO(repo.save(SupplierMapper.toEntity(dto)));
    }

    @Override
    public SupplierDTO getSupplier(Long id) {
        return SupplierMapper.toDTO(
                repo.findById(id).orElseThrow(() -> new RuntimeException("Supplier not found"))
        );
    }

    @Override
    public List<SupplierDTO> getAllSuppliers() {
        return SupplierMapper.toDTOList(repo.findAll());
    }

    @Override
    public SupplierDTO updateSupplier(Long id, SupplierCreateDTO dto) {
        Supplier s = repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Supplier not found"));
        SupplierMapper.updateEntity(s, dto);
        return SupplierMapper.toDTO(repo.save(s));
    }

    @Override
    public void deleteSupplier(Long id) {
        repo.deleteById(id);
    }
}
