package com.codeup;
import com.codeup.database.DatabaseConnection;

import java.sql.*;
import java.util.List;

public class ProductoRepositorio implements Repositorio<Productos>{

@Override
public void crear(Productos p) throws SQLException {
    String sql = "INSERT INTO productos(nombre, precio, cantidad) VALUES (?,?,?, ?)";
    try (Connection conn = DatabaseConnection.getConnection();
    PreparedStatement ps = conn.prepareStatement(sql)
    ){

        String name = p.getNombre();
        double price = p.getPrecio();
        int stock = p.getCantidad();

       ps.setString(1, name);

       ps.setDouble(2, price);

       ps.setInt(3, stock);

       int filas = ps.executeUpdate();
       if(filas > 0){
           System.out.println("Agregado exitosamente");
       }

    } catch (SQLException e) {
        System.out.println("Error al crear el producto" + e.getMessage());
    }

    }

    @Override
    public Productos buscarPorId(int id) {
    String sql = "SELECT id_producto, nombre, precio, cantidad FROM productos WHERE id_producto = ?";
    Productos productos = null;
    try(Connection db = DatabaseConnection.getConnection();
        PreparedStatement ps = db.prepareStatement(sql);
    ) {
       ps.setInt(1, id);
       try(ResultSet rs = ps.executeQuery()){
           if(rs.next()){
               String nombre = rs.getString("nombre");
               double precio = rs.getDouble("precio");
               int cantidad = rs.getInt("cantidad");

               productos = new Productos(nombre, precio, cantidad);
               productos.setId(rs.getInt("id_producto"));
           }
       }
    } catch (SQLException e) {
        throw new RuntimeException(e);
    }
        return productos;
    }

    @Override
    public List<Productos> listar() {
        return List.of();
    }

    @Override
    public void actualizar(Productos productos) {

    }

    @Override
    public void eliminar(int id) {

    }


}


