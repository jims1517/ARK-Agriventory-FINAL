package com.ark.agriventory.dto.transaction;

import lombok.Data;

@Data
public class TransactionDTO {
    private Long id;
    private String transactionDate;
    private double totalAmount;
}
