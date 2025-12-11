package com.nav.agriventory.models;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
public class StockRecord {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer stockRecordId;

    private Integer quantity;
    private Double unitPrice;
    private LocalDate lastUpdated;

    @ManyToOne
    @JoinColumn(name = "product_id")
    private Product product;

    @ManyToOne
    @JoinColumn(name = "supplier_id")
    private Supplier supplier;

    // getters/setters
    public Integer getStockRecordId() { return stockRecordId; }
    public void setStockRecordId(Integer stockRecordId) { this.stockRecordId = stockRecordId; }
    public Integer getQuantity() { return quantity; }
    public void setQuantity(Integer quantity) { this.quantity = quantity; }
    public Double getUnitPrice() { return unitPrice; }
    public void setUnitPrice(Double unitPrice) { this.unitPrice = unitPrice; }
    public LocalDate getLastUpdated() { return lastUpdated; }
    public void setLastUpdated(LocalDate lastUpdated) { this.lastUpdated = lastUpdated; }
    public Product getProduct() { return product; }
    public void setProduct(Product product) { this.product = product; }
    public Supplier getSupplier() { return supplier; }
    public void setSupplier(Supplier supplier) { this.supplier = supplier; }
}
