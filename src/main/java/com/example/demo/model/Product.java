package com.example.demo.model;

import java.math.BigDecimal;
import java.sql.Timestamp;

// คลาสนี้เป็น Plain Old Java Object (POJO) สำหรับเก็บข้อมูลสินค้า
public class Product {

    private Long id;
    private String name;
    private BigDecimal price;
    private Timestamp createdAt;

    // Constructors
    public Product() {
    }

    public Product(Long id, String name, BigDecimal price, Timestamp createdAt) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.createdAt = createdAt;
    }

    // Getters and Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }

    public Timestamp getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(Timestamp createdAt) {
        this.createdAt = createdAt;
    }
}
