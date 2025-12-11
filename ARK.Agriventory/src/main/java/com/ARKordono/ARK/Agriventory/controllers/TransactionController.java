package com.ark.agriventory.controllers;

import com.ark.agriventory.dto.transaction.TransactionCreateDTO;
import com.ark.agriventory.dto.transaction.TransactionDTO;
import com.ark.agriventory.services.TransactionService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/transactions")
public class TransactionController {

    private final TransactionService transactionService;

    public TransactionController(TransactionService transactionService) {
        this.transactionService = transactionService;
    }

    @PostMapping
    public ResponseEntity<TransactionDTO> create(@RequestBody TransactionCreateDTO dto) {
        return ResponseEntity.ok(transactionService.createTransaction(dto));
    }

    @GetMapping
    public ResponseEntity<List<TransactionDTO>> getAll() {
        return ResponseEntity.ok(transactionService.getAllTransactions());
    }

    @GetMapping("/{id}")
    public ResponseEntity<TransactionDTO> getOne(@PathVariable Integer id) {
        return ResponseEntity.ok(transactionService.getTransaction(id));
    }
}
