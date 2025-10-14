package com.auto.express.util.impl;

import com.auto.express.util.ProductValidation;

public class ProductValidationImpl implements ProductValidation {
    @Override
    public boolean isValidCode(String code) {
        return code != null && !code.trim().isEmpty();
    }

    @Override
    public boolean isValidName(String name) {
        return name != null && !name.trim().isEmpty();
    }

    @Override
    public boolean isValidDescr(String description) {
        return description != null && !description.trim().isEmpty();
    }

    @Override
    public boolean isValidStock(int stock) {
        return stock >= 0;
    }

    @Override
    public boolean isValidPrice(double price) {
        return price >=0;
    }
}
