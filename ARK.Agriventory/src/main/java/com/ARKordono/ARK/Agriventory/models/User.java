package com.nav.agriventory.models;

import jakarta.persistence.*;
import java.util.List;

@Entity
@Table(name = "users")
public class User {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer userId;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false, unique = true)
    private String email;

    private String password;

    @OneToMany(mappedBy = "user", cascade = CascadeType.ALL)
    private List<SalesTransaction> transactions;

    // getters/setters
    public Integer getUserId() { return userId; }
    public void setUserId(Integer userId) { this.userId = userId; }
    public String getName() { return name;}
    public void setName(String name) { this.name = name; }
    public String getEmail() { return email;}
    public void setEmail(String email) { this.email = email; }
    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }
    public List<SalesTransaction> getTransactions() { return transactions; }
    public void setTransactions(List<SalesTransaction> transactions) { this.transactions = transactions; }
}
