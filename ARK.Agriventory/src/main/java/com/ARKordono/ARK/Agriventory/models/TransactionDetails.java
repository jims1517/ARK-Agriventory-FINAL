package com.nav.agriventory.models;

import jakarta.persistence.*;

@Entity
public class TransactionDetails {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer transactionDetailsId;

    private Integer quantity;
    private Double basePrice;
    private Double listPrice;

    @ManyToOne
    @JoinColumn(name = "product_id")
    private Product product;

    @ManyToOne
    @JoinColumn(name = "transaction_id")
    private SalesTransaction transaction;

    // getters/setters
    public Integer getTransactionDetailsId() { return transactionDetailsId; }
    public void setTransactionDetailsId(Integer transactionDetailsId) { this.transactionDetailsId = transactionDetailsId; }
    public Integer getQuantity() { return quantity; }
    public void setQuantity(Integer quantity) { this.quantity = quantity; }
    public Double getBasePrice() { return basePrice; }
    public void setBasePrice(Double basePrice) { this.basePrice = basePrice; }
    public Double getListPrice() { return listPrice; }
    public void setListPrice(Double listPrice) { this.listPrice = listPrice; }
    public Product getProduct() { return product; }
    public void setProduct(Product product) { this.product = product; }
    public SalesTransaction getTransaction() { return transaction; }
    public void setTransaction(SalesTransaction transaction) { this.transaction = transaction; }
}
