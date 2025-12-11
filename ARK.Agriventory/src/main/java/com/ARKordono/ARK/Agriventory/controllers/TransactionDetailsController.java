package com.ark.agriventory.controllers;

import com.ark.agriventory.dto.transactiondetails.TransactionDetailsCreateDTO;
import com.ark.agriventory.dto.transactiondetails.TransactionDetailsDTO;
import com.ark.agriventory.services.TransactionDetailsService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/transaction-details")
public class TransactionDetailsController {

    private final TransactionDetailsService transactionDetailsService;

    public TransactionDetailsController(TransactionDetailsService transactionDetailsService) {
        this.transactionDetailsService = transactionDetailsService;
    }

    @PostMapping
    public ResponseEntity<TransactionDetailsDTO> create(@RequestBody TransactionDetailsCreateDTO dto) {
        return ResponseEntity.ok(transactionDetailsService.createTransactionDetails(dto));
    }

    @GetMapping
    public ResponseEntity<List<TransactionDetailsDTO>> getAll() {
        return ResponseEntity.ok(transactionDetailsService.getAllTransactionDetails());
    }

    @GetMapping("/{id}")
    public ResponseEntity<TransactionDetailsDTO> getOne(@PathVariable Integer id) {
        return ResponseEntity.ok(transactionDetailsService.getTransactionDetails(id));
    }
}
