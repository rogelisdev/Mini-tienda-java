package com.auto.express.DAO;

import com.auto.express.model.Supplier;

import java.util.List;

public interface SupplierDAO {
    void add(Supplier supplier);
    Supplier findById(int id);
    List<Supplier> ListProducts();
    boolean updateSupplier(Supplier supplier);
    void deleteSupplier(int id);
}
