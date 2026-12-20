package com.prathibah.banking_api;

import jakarta.persistence.*;

@Entity
public class Account {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String holderName;
    private Double balance;

    public Account() {}

    public Account(String holderName, Double balance) {
        this.holderName = holderName;
        this.balance = balance;
    }

    public Long getId() { return id; }
    public String getHolderName() { return holderName; }
    public void setHolderName(String holderName) { this.holderName = holderName; }
    public Double getBalance() { return balance; }
    public void setBalance(Double balance) { this.balance = balance; }
}