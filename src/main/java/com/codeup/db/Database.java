package com.codeup.db;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Database {
    private static final String url ="jdbc:mysql://localhost:3306/libronova";
    private static final String user =  "root";
    private static final String pass = "Admin123*";


    public static Connection getConexion() throws SQLException {
        return DriverManager.getConnection(url,user,pass);
    }
}
