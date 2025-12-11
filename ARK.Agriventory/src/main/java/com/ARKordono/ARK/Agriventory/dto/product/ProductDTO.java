package com.ark.agriventory.dto.product;

import lombok.Data;

@Data
public class ProductDTO {
    private Long id;
    private String name;
    private String categoryName;
    private String supplierName;
    private int stock;
    private double price;
}
