package com.codeup;

import java.sql.SQLException;

public class Main {
    public static void main(String[] args) throws SQLException {
        ProductoRepositorio repo = new ProductoRepositorio();
        Productos encontrado = repo.buscarPorId(1);
        System.out.println("producto encontrado: " + encontrado.getNombre() + "|" + " precio: " + encontrado.getPrecio());
    }

}
