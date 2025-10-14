package com.auto.express.model;

public class Supplier {
    private int id;
    private String ruc;
    private String companyName;
    private String phoneNumber;
    private boolean available;

    public Supplier(){};

    public Supplier(String ruc, String companyName, String phoneNumber, boolean available) {
        this.ruc = ruc;
        this.companyName = companyName;
        this.phoneNumber = phoneNumber;
        this.available = available;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getRuc() {
        return ruc;
    }

    public void setRuc(String ruc) {
        this.ruc = ruc;
    }

    public String getCompanyName() {
        return companyName;
    }

    public void setCompanyName(String companyName) {
        this.companyName = companyName;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public boolean isAvailable() {
        return available;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }
}
