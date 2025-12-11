package com.project.service.inventory;

import com.project.dto.inventory.InventoryCreateDTO;
import com.project.dto.inventory.InventoryDTO;

import java.util.List;

public interface InventoryService {
    InventoryDTO createInventory(InventoryCreateDTO dto);
    InventoryDTO getInventory(Long id);
    List<InventoryDTO> getAllInventory();
    InventoryDTO updateInventory(Long id, InventoryCreateDTO dto);
}
