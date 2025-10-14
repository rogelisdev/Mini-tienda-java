package com.auto.express.util;

public interface SupplierValidation {
    boolean isValidRuc(String ruc);
    boolean isValidCompanyName(String name);
    boolean isValidPhonenumber(String phone);
    boolean isValidAvailable();
}
