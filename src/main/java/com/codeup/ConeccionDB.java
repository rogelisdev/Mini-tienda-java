package com.codeup;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ConeccionDB {
    public static void main(String[] args) {
        //Definicion de parametros de conexion
        String vendor = "com.mysql.jdbc.Driver";
        String host = "localhost";
        String port = "3306";
        String db = "rogelis";
        String user = "rogelis";
        String pass = "Ro12345*";

        //construccion de la url jdbc
        String url = vendor.equals("com.mysql.jdbc.Driver")
                ? String.format("jdbc:mysql://%s:%s/%s", host, port, db )
                : String.format("jdbc:mysql://%s:%s/%s?useSS" +
                "}=false&serverTimezone=UTC", host, port, db);

        // 1) Conexion
        try(Connection conn = DriverManager.getConnection(url,user,pass)) {
            System.out.println("Conexion OK");

            // 2) INSERT con PreparedStatement (evita inyección SQL)
            // Usar PreparedStatement es fundamental para seguridad y performance

            String insertSql = "INSERT INTO productos(nombre,precio,cantidad) VALUES(?, ?, ?)";
            try (PreparedStatement ps = conn.prepareStatement(insertSql)){
                ps.setString(1, "Lavadora");
                ps.setDouble(2, 250.99);
                ps.setInt(3,10);
                int filas = ps.executeUpdate();
                System.out.println("Filas insertadas: " + filas);
            }

            // 3) SELECT y mapeo manual
            // Aquí se consulta la tabla y se recorre el ResultSet para mostrar los datos

            String selectSql = "SELECT id, nombre, precio, cantidad FROM productos";
            List<String> filas = new ArrayList<>();

            try(Statement st = conn.createStatement();
            ResultSet rs = st.executeQuery(selectSql)) {
                while(rs.next()){
                    filas.add(
                            rs.getInt("id") + " | " +
                            rs.getString("nombre") + " | " +
                                    rs.getDouble("precio") + "$" + " | " +
                                    rs.getInt("cantidad")
                    );
                }

            }
            filas.forEach(System.out::println);
            // 4) Transacción manual (ejemplo simple)
            // Las transacciones permiten agrupar varias operaciones y asegurar que todas se ejecuten correctamente

            conn.setAutoCommit(false);
            try(PreparedStatement ps = conn.prepareStatement("UPDATE productos SET nombre=? WHERE precio=?")){
                ps.setString(1, "Lavadora");
                ps.setDouble(2, 250.99);;
                ps.executeUpdate();
                conn.commit();
            } catch (SQLException ex){
                conn.rollback(); // Si ocurre un error, se revierte la transacción
                throw ex;
            }
        } catch (SQLException e) {
            // Manejo básico de errores: en producción, deberías loggear y mostrar mensajes claros
            e.printStackTrace();
        }




    }
}