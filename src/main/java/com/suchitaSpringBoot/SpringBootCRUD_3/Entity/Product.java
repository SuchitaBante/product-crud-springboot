package com.suchitaSpringBoot.SpringBootCRUD_3.Entity;

import jakarta.persistence.*;

@Entity
@Table(name="products")
public class Product {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Product name is required")
    private String name;


    private  Double price;

    @NotBlank(message = "Category name is required")
    private  String category;

    @NotBlank(message = "Brand name is required")
     private String brand;

    @NotBlank(message = "Stock name is required")
    private  Integer stock;

    private Product(){

    }

    public Product(String name, Double price, String category, String brand, Integer stock) {
        this.name = name;
        this.price = price;
        this.category = category;
        this.brand = brand;
        this.stock = stock;
    }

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

    public Double getPrice() {
        return price;
    }

    public void setPrice(Double price) {
        this.price = price;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public Integer getStock() {
        return stock;
    }

    public void setStock(Integer stock) {
        this.stock = stock;
    }
}

