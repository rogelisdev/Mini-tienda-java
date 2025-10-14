package com.auto.express.DAO.impl;

import com.auto.express.DAO.ProductDAO;
import com.auto.express.database.ConnectionDB;
import com.auto.express.exception.SqlConnectionException;
import com.auto.express.model.Product;

import javax.swing.*;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ProductDAOImpl implements ProductDAO {

    @Override
    public void add(Product product) {
        String sql = "INSERT INTO products(id_code, product_name, product_description, stock, price) VALUES (?,?,?,?,?)";
        try(Connection conn = ConnectionDB.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql)){
            ps.setString(1, product.getCode());
            ps.setString(2, product.getName());
            ps.setString(3, product.getDescription());
            ps.setInt(4, product.getStock());
            ps.setDouble(5, product.getPrice());

            int fila = ps.executeUpdate();
            if(fila > 0){
                System.out.println("Added successfully" + product.getName());
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public Product findById(int id) {
        String sql = "SELECT * FROM products WHERE id = ?";
        try(Connection conn = ConnectionDB.getConnection();
        PreparedStatement ps = conn.prepareStatement(sql)){
            ps.setInt(1, id);

            try(ResultSet rs = ps.executeQuery()){
                if (rs.next()){
                    String code = rs.getString("id_code");
                    String name = rs.getString("product_name");
                    String description = rs.getString("product_description");
                    int stock = rs.getInt("stock");
                    double price = rs.getDouble("price");

                    Product product = new Product(code,name,description,stock,price);
                    product.setId(rs.getInt("id"));

                    return  product;

                } else {
                    throw new SqlConnectionException("id no existe o verifica los datos ingresados con la base de datos");
                }

            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

    }

    @Override
    public List<Product> listProduct() {
        String sql = "SELECT * FROM products";
        List<Product> array = new ArrayList<>();
        try(Connection conn = ConnectionDB.getConnection();
        PreparedStatement ps = conn.prepareStatement(sql);
        ResultSet rs = ps.executeQuery()){

            while (rs.next()){
            int id = rs.getInt("id");
            String code = rs.getString("id_code");
            String name = rs.getString("product_name");
            String description = rs.getString("product_description");
            int stock = rs.getInt("stock");
            double price = rs.getDouble("price");

            Product product = new Product(code, name, description, stock, price);
            product.setId(id);
            array.add(product);
            }


        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return array;
    }

    @Override
    public boolean updateProduct(Product product) {
        String sql = "UPDATE products SET price = ? WHERE id = ?";
        try(Connection conn = ConnectionDB.getConnection();
        PreparedStatement ps = conn.prepareStatement(sql)){
            ps.setDouble(1, product.getPrice());
            ps.setInt(2, product.getId());

            int fila = ps.executeUpdate();
            if(fila > 0){
                JOptionPane.showMessageDialog(null, "Updated successfully");
                return true;
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return false;
    }

    @Override
    public void deleteProduct(int id) {
        String sql = "DELETE FROM products WHERE id = ?";
        try(Connection conn = ConnectionDB.getConnection();
        PreparedStatement ps = conn.prepareStatement(sql)){
            ps.setInt(1, id);
            int fila = ps.executeUpdate();
            if(fila > 0){
                JOptionPane.showMessageDialog(null,"Deleted successfully");
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

    }
}
