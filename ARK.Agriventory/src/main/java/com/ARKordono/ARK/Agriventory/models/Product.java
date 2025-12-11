package com.nav.agriventory.models;

import jakarta.persistence.*;
import java.util.List;

@Entity
public class Product {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer productId;

    @Column(nullable = false)
    private String productName;

    private String description;

    @Column(nullable = false)
    private Double basePrice;

    @Column(nullable = false)
    private Double listPrice;

    @ManyToOne
    @JoinColumn(name = "category_id")
    private Category category;

    @OneToMany(mappedBy = "product")
    private List<StockRecord> stockRecords;

    @OneToMany(mappedBy = "product")
    private List<TransactionDetails> transactionDetails;

    // getters/setters
    public Integer getProductId() { return productId; }
    public void setProductId(Integer productId) { this.productId = productId; }
    public String getProductName() { return productName; }
    public void setProductName(String productName) { this.productName = productName; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public Double getBasePrice() { return basePrice; }
    public void setBasePrice(Double basePrice) { this.basePrice = basePrice; }
    public Double getListPrice() { return listPrice; }
    public void setListPrice(Double listPrice) { this.listPrice = listPrice; }
    public Category getCategory() { return category; }
    public void setCategory(Category category) { this.category = category; }
    public List<StockRecord> getStockRecords() { return stockRecords; }
    public void setStockRecords(List<StockRecord> stockRecords) { this.stockRecords = stockRecords; }
    public List<TransactionDetails> getTransactionDetails() { return transactionDetails; }
    public void setTransactionDetails(List<TransactionDetails> transactionDetails) { this.transactionDetails = transactionDetails; }
}
