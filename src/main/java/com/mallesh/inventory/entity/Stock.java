package com.mallesh.inventory.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "stock")
public class Stock {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int stockId;

    private int quantity;
    private String transactionType; // "IN" or "OUT"

    @ManyToOne
    @JoinColumn(name = "product_id")
    private Product product;

    // --- MANUAL GETTERS AND SETTERS (Fixes "Undefined" errors) ---
    public int getStockId() { return stockId; }
    public void setStockId(int stockId) { this.stockId = stockId; }

    public int getQuantity() { return quantity; }
    public void setQuantity(int quantity) { this.quantity = quantity; }

    public String getTransactionType() { return transactionType; }
    public void setTransactionType(String transactionType) { this.transactionType = transactionType; }

    public Product getProduct() { return product; }
    public void setProduct(Product product) { this.product = product; }
}