package com.auto.express.util;

public interface ProductValidation {
    boolean isValidCode(String code);
    boolean isValidName(String name);
    boolean isValidDescr(String description);
    boolean isValidStock(int stock);
    boolean isValidPrice(double price);
}
