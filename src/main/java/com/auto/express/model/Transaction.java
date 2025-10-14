package com.auto.express.model;

import java.time.Instant;

public class Transaction {
    private int id;
    private int id_supplier;
    private String code_product;
    private int stock;
    private Instant saleDate;
    private String statu;

    public Transaction(){};

    public Transaction(int id_supplier, String code_product, int stock, Instant saleDate, String statu) {
        this.id_supplier = id_supplier;
        this.code_product = code_product;
        this.stock = stock;
        this.saleDate = saleDate;
        this.statu = statu;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getId_supplier() {
        return id_supplier;
    }

    public void setId_supplier(int id_supplier) {
        this.id_supplier = id_supplier;
    }

    public String getCode_product() {
        return code_product;
    }

    public void setCode_product(String code_product) {
        this.code_product = code_product;
    }

    public int getStock() {
        return stock;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }

    public Instant getSaleDate() {
        return saleDate;
    }

    public void setSaleDate(Instant saleDate) {
        this.saleDate = saleDate;
    }

    public String getStatu() {
        return statu;
    }

    public void setStatu(String statu) {
        this.statu = statu;
    }
}

