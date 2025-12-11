package com.ark.agriventory.controllers;

import com.ark.agriventory.dto.stock.StockRecordCreateDTO;
import com.ark.agriventory.dto.stock.StockRecordDTO;
import com.ark.agriventory.services.StockRecordService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/stock-records")
public class StockRecordController {

    private final StockRecordService stockRecordService;

    public StockRecordController(StockRecordService stockRecordService) {
        this.stockRecordService = stockRecordService;
    }

    @PostMapping
    public ResponseEntity<StockRecordDTO> create(@RequestBody StockRecordCreateDTO dto) {
        return ResponseEntity.ok(stockRecordService.createStockRecord(dto));
    }

    @GetMapping
    public ResponseEntity<List<StockRecordDTO>> getAll() {
        return ResponseEntity.ok(stockRecordService.getAllStockRecords());
    }

    @GetMapping("/{id}")
    public ResponseEntity<StockRecordDTO> getOne(@PathVariable Integer id) {
        return ResponseEntity.ok(stockRecordService.getStockRecord(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<StockRecordDTO> update(@PathVariable Integer id,
                                                 @RequestBody StockRecordCreateDTO dto) {
        return ResponseEntity.ok(stockRecordService.updateStockRecord(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Integer id) {
        stockRecordService.deleteStockRecord(id);
        return ResponseEntity.noContent().build();
    }
}
