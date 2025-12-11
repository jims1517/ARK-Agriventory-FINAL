package com.ark.agriventory.dto.transactiondetails;

import lombok.Data;

@Data
public class TransactionDetailsDTO {
    private Long id;
    private Long productId;
    private int quantity;
    private double price;
}
