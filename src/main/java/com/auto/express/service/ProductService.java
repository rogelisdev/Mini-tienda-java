package com.auto.express.service;

import com.auto.express.model.Product;

import java.util.List;

public interface ProductService {
    void registerProduct(Product product);
    Product findProductById(int id); // Añade parámetro y tipo de retorno
    void updateProduct(Product product);  // Especifica que recibe un Product
    void deleteProduct(int id);     // Especifica que recibe el código
    List<Product> allProducts();
}
