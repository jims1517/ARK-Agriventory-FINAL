package com.ark.agriventory.dto.transactiondetails;

import lombok.Data;

@Data
public class TransactionDetailsCreateDTO {
    private Long productId;
    private int quantity;
    private double price;
}
