package com.auto.express.DAO;

import com.auto.express.model.Product;

import java.sql.Connection;
import java.util.List;

public interface ProductDAO {
    void add(Product product);
    Product findById(int id);
    List<Product> listProduct();
    boolean updateProduct(Product product);
    void deleteProduct(int id);

    Product find(Connection conn, String codeProduct);
}
