package com.auto.express.util.impl;

import com.auto.express.util.SupplierValidation;

public class SupplierValidationImpl implements SupplierValidation {
    @Override
    public boolean isValidRuc(String ruc) {
        if(ruc == null || ruc.trim().isEmpty()){return false;}
        return ruc.matches("\\d{11}");
    }

    @Override
    public boolean isValidCompanyName(String name) {
        return name != null || name.trim().isEmpty();
    }

    @Override
    public boolean isValidPhonenumber(String phone) {
       if(phone != null && phone.trim().isEmpty()){
           return false;
       }
       return phone.matches("\\+?\\d{9,15}");
    }

    @Override
    public boolean isValidAvailable() {
        return true;
    }
}
