package com.codeup;

import java.sql.SQLException;

public class Main {
    public static void main(String[] args) throws SQLException {
        ProductoRepositorio repo = new ProductoRepositorio();
        repo.eliminar(2);
        System.out.println("producto eliminado");
    }

}
