package com.codeup;
import com.codeup.database.DatabaseConnection;

import java.sql.*;
import java.util.ArrayList;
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
    String sql = "SELECT * FROM productos";
    List<Productos> productos = new ArrayList<>();

    try(Connection conn = DatabaseConnection.getConnection();
    PreparedStatement ps = conn.prepareStatement(sql);
    ResultSet rs = ps.executeQuery();)
    { while (rs.next()){
        int id = rs.getInt("id_producto");
        String nombre = rs.getString("nombre");
        double precio = rs.getDouble("precio");
        int cantidad = rs.getInt("cantidad");

        Productos producto = new Productos(nombre, precio, cantidad);

        producto.setId(id);

        productos.add(producto);
    }

    } catch (SQLException e) {
        throw new RuntimeException(e);
    }
        return productos;
    }

    @Override
    public void actualizar(Productos productos) {
    String sql = "UPDATE productos SET nombre = ?, precio = ?, cantidad = ? WHERE id_producto = ?";
    try (Connection conn = DatabaseConnection.getConnection();
         PreparedStatement ps = conn.prepareStatement(sql);
    ){
        ps.setString(1, productos.getNombre());
        ps.setDouble(2, productos.getPrecio());
        ps.setInt(3, productos.getCantidad());
        ps.setInt(4, productos.getId());
        
        int fila = ps.executeUpdate();
        
        if(fila > 0 ){
            System.out.println("Producto actualizado satisfactoriamente.");
        }
        
        
    } catch (SQLException e) {
        throw new RuntimeException(e);
    }
    
    }

    @Override
    public void eliminar(int id) {
    String sql = "DELETE FROM productos WHERE id_producto = ?";
    try( Connection conn = DatabaseConnection.getConnection();
         PreparedStatement ps = conn.prepareStatement(sql);
            ){
        
        ps.setInt(1, id);
        
        int fila = ps.executeUpdate();
        
        if(fila > 0){
            System.out.println("Producto eliminado correctamente.");
        }
        
    } catch (SQLException e) {
        throw new RuntimeException(e);
    }
    }


}


