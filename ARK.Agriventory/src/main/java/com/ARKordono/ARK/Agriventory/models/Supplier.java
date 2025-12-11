package com.nav.agriventory.models;

import jakarta.persistence.*;
import java.util.List;

@Entity
public class Supplier {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer supplierId;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false)
    private Integer contactInfo;

    @Column(nullable = false)
    private String address;

    @OneToMany(mappedBy = "supplier")
    private List<StockRecord> stockRecords;

    // getters/setters
    public Integer getSupplierId() { return supplierId; }
    public void setSupplierId(Integer supplierId) { this.supplierId = supplierId; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public Integer getContactInfo() { return contactInfo; }
    public void setContactInfo(Integer contactInfo) { this.contactInfo = contactInfo; }
    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }
    public List<StockRecord> getStockRecords() { return stockRecords; }
    public void setStockRecords(List<StockRecord> stockRecords) { this.stockRecords = stockRecords; }
}
