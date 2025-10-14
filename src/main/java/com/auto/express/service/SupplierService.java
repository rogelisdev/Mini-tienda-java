package com.auto.express.service;

import com.auto.express.model.Supplier;

import java.util.List;

public interface SupplierService {
    void register(Supplier supplier);
    Supplier findById(int id); // Añade parámetro y tipo de retorno
    void update(Supplier supplier);  // Especifica que recibe un Product
    void delete(int id);     // Especifica que recibe el código
    List<Supplier> all();
}
