package com.auto.express.model;

public class Product {
    private int id;
    private String code;
    private String name;
    private String description;
    private int stock;
    private double price;

    public Product(){}

    public Product(String code, String name, String description, int stock, double price) {
        this.id = id;
        this.code = code;
        this.name = name;
        this.description = description;
        this.stock = stock;
        this.price = price;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public int getStock() {
        return stock;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public String toString(){
        return "Repuesto: " + id + " Code " + code + " Name: " + name + " Description: " + description + " Stock: " + stock + " Price: " + price;
    }
}
