package com.codeup.dao;

import com.codeup.db.Database;
import com.codeup.domain.Libro;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class LibroDAO {

    /**
     * Busca un Libro por su ISBN.
     * Este método es crítico para la validación de stock en PrestamoDAO.
     * Recibe la conexión para ser usado DENTRO de una transacción.
     */
    public Libro buscarPorISBN(Connection conn, String isbn) throws SQLException {
        String sql = "SELECT * FROM Libro WHERE isbn = ?";
        Libro libro = null;

        // Usamos el 'conn' recibido, NO abrimos una nueva conexión.
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, isbn);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    libro = new Libro();
                    libro.setId(rs.getInt("id"));
                    libro.setIsbn(rs.getString("isbn"));
                    libro.setTitulo(rs.getString("titulo"));
                    libro.setAutor(rs.getString("autor"));
                    libro.setStockTotal(rs.getInt("stock_total"));
                    // Campo crítico para el préstamo
                    libro.setStockDisponible(rs.getInt("stock_disponible"));
                }
            }
        }
        // No cerramos el 'conn' aquí, lo hará la transacción de PrestamoDAO.
        return libro;
    }

    // --- Otros métodos CRUD (Opcionales, necesarios para la gestión) ---

    /**
     * Implementación completa del CRUD: Inserta un nuevo libro.
     * (Usaremos la conexión normal, abriendo y cerrando dentro del método)
     */
    public void insertar(Libro libro) throws SQLException {
        String sql = "INSERT INTO Libro (isbn, titulo, autor, stock_total, stock_disponible) VALUES (?, ?, ?, ?, ?)";

        try (Connection conn = Database.getConexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, libro.getIsbn());
            ps.setString(2, libro.getTitulo());
            ps.setString(3, libro.getAutor());
            ps.setInt(4, libro.getStockTotal());
            ps.setInt(5, libro.getStockDisponible());

            ps.executeUpdate();
        }
        // Nota: Por simplicidad, omitimos la recuperación del ID autogenerado aquí.
    }
}

