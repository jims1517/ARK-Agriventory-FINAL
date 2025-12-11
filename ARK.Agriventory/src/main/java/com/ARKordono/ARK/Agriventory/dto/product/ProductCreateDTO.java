package com.ark.agriventory.dto.product;

import lombok.Data;

@Data
public class ProductCreateDTO {
    private String name;
    private Long categoryId;
    private Long supplierId;
    private int stock;
    private double price;
}
