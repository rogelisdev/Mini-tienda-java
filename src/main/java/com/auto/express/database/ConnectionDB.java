package com.auto.express.database;

import com.auto.express.exception.SqlConnectionException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConnectionDB {
    private static final String url = System.getenv().getOrDefault("DB_URL", "jdbc:mysql://localhost:3306/autoexpress");
    private static final String user = System.getenv().getOrDefault("DB_USER", "root");
    private static final String pass = System.getenv().getOrDefault("DB_PASS","Admin123*" );


    public static Connection getConnection() throws SQLException {
        try {
            if (url == null || user == null || pass == null) {
                throw new SqlConnectionException("Las credenciales de conexion son incorrectas, revisa nuevamente");

            }
            Connection conn = DriverManager.getConnection(url,user,pass);
            return conn;
        } catch (Exception e) {
            throw new RuntimeException(e);
        }

    }
}

/*  try {
            Connection conn = ConnectionDB.getConnection();
            if (conn != null) {
                System.out.println("Conexión exitosa");
                conn.close();
            } else {
                System.out.println("No se pudo establecer la conexión.");
            }
        } catch (Exception e) {
            System.out.println(e.getMessage());
        } */
