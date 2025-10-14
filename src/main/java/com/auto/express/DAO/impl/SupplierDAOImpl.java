package com.auto.express.DAO.impl;

import com.auto.express.DAO.SupplierDAO;
import com.auto.express.database.ConnectionDB;
import com.auto.express.exception.SqlConnectionException;
import com.auto.express.model.Supplier;

import javax.swing.*;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class SupplierDAOImpl implements SupplierDAO {
    @Override
    public void add(Supplier supplier) {
        String sql = "INSERT INTO suppliers(ruc,companyname,phonenumber,available) VALUES (?,?,?,?)";
        try(Connection conn = ConnectionDB.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql)){
            ps.setString(1, supplier.getRuc());
            ps.setString(2, supplier.getCompanyName());
            ps.setString(3, supplier.getPhoneNumber());
            ps.setBoolean(4, supplier.isAvailable() );


            int fila = ps.executeUpdate();
            if(fila > 0){
                System.out.println("Added successfully" + supplier.getCompanyName());
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public Supplier findById(int id) {
        String sql = "SELECT * FROM products WHERE id = ?";
        try(Connection conn = ConnectionDB.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql)){
            ps.setInt(1, id);

            try(ResultSet rs = ps.executeQuery()){
                if (rs.next()){
                    String ruc = rs.getString("ruc");
                    String name = rs.getString("companyname");
                    String phone = rs.getString("phonenumber");
                    boolean available = rs.getBoolean("available");

                    Supplier supplier = new Supplier(ruc,name,phone,available);
                    supplier.setId(rs.getInt("id"));

                    return  supplier;

                } else {
                    throw new SqlConnectionException("id no existe o verifica los datos ingresados con la base de datos");
                }

            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public List<Supplier> ListProducts() {
        String sql = "SELECT * FROM products";
        List<Supplier> array = new ArrayList<>();
        try(Connection conn = ConnectionDB.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery()){

            while (rs.next()){
                int id = rs.getInt("id");
                String ruc = rs.getString("ruc");
                String name = rs.getString("companyname");
                String phone = rs.getString("phonenumber");
                boolean available = rs.getBoolean("available");


                Supplier supplier = new Supplier(ruc,name,phone,available);
                supplier.setId(id);
                array.add(supplier);
            }


        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return array;
    }

    @Override
    public boolean updateSupplier(Supplier supplier) {
        String sql = "UPDATE products SET phonenumber = ? WHERE id = ?";
        try(Connection conn = ConnectionDB.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql)){
            ps.setString(1, supplier.getPhoneNumber());
            ps.setInt(2, supplier.getId());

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
    public void deleteSupplier(int id) {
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
