package com.codeup.database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseConnection {
    private static final String vendor = "com.mysql.jdbc.Driver";
    private static final String host = "localhost";
    private static final String port = "3306";
    private static final String db = "rogelis";
    private static final String user = "rogelis";
    private static final String pass = "Ro12345*";


    private static final String url = vendor.equals("com.mysql.jdbc.Driver")
            ? String.format("jdbc:mysql://%s:%s/%s", host, port, db )
            : String.format("jdbc:mysql://%s:%s/%s?useSS" +
            "}=false&serverTimezone=UTC", host, port, db);

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(url, user, pass);
    }
}
