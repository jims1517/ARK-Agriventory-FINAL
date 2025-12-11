package com.project.service.inventory;

import com.project.dto.inventory.InventoryCreateDTO;
import com.project.dto.inventory.InventoryDTO;
import com.project.entity.Inventory;
import com.project.mapper.InventoryMapper;
import com.project.repository.InventoryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class InventoryServiceImpl implements InventoryService {

    private final InventoryRepository repo;

    @Override
    public InventoryDTO createInventory(InventoryCreateDTO dto) {
        return InventoryMapper.toDTO(repo.save(InventoryMapper.toEntity(dto)));
    }

    @Override
    public InventoryDTO getInventory(Long id) {
        return InventoryMapper.toDTO(
                repo.findById(id).orElseThrow(() -> new RuntimeException("Inventory not found"))
        );
    }

    @Override
    public List<InventoryDTO> getAllInventory() {
        return InventoryMapper.toDTOList(repo.findAll());
    }

    @Override
    public InventoryDTO updateInventory(Long id, InventoryCreateDTO dto) {
        Inventory inv = repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Inventory not found"));
        InventoryMapper.updateEntity(inv, dto);
        return InventoryMapper.toDTO(repo.save(inv));
    }
}
