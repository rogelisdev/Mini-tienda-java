package com.codeup.dao;

import com.codeup.db.Database;
import com.codeup.domain.Prestamo;

import java.sql.*;

public class PrestamoDAO {
    private LibroDAO libroDAO = new LibroDAO(); // Requerido para actualizar stock
    private SocioDAO socioDAO = new SocioDAO(); // Requerido para validación

    public boolean registrarPrestamo(Prestamo prestamo) throws Exception {

        Connection conn = null;
        boolean success = false;

        try {
            conn = Database.getConexion();
            conn.setAutoCommit(false); // INICIO DE TRANSACCIÓN

            // [Lógica de VALIDACIÓN de Stock y Socio Activo OMITIDA por brevedad, pero es NECESARIA aquí]

            // --- INSERCIÓN DEL REGISTRO DE PRÉSTAMO ---
            String sqlPrestamo = "INSERT INTO Prestamo (id_socio, isbn_libro, fecha_prestamo, estado) VALUES (?, ?, ?, ?)";

            try (PreparedStatement psPrestamo = conn.prepareStatement(sqlPrestamo, Statement.RETURN_GENERATED_KEYS)) {

                // --- MANEJO DE CLAVES FORÁNEAS (FK) ---

                // 1. FK: id_socio (int)
                psPrestamo.setInt(1, prestamo.getIdSocio());

                // 2. FK: isbn_libro (String)
                psPrestamo.setString(2, prestamo.getIsbnLibro());

                // --- OTROS CAMPOS ---
                Date fechaSQL = Date.valueOf(prestamo.getFechaPrestamo());
                psPrestamo.setDate(3, fechaSQL);
                psPrestamo.setString(4, prestamo.getEstado());

                psPrestamo.executeUpdate();
                // [Recuperación del ID autogenerado, etc.]
            }

            // [Lógica para actualizar stock usando el método auxiliar]
            actualizarStock(conn, prestamo.getIsbnLibro(), libro.getStockDisponible() - 1); // Asumiendo que 'libro' fue recuperado y validado

            conn.commit();
            success = true;

        } catch (SQLException | RuntimeException e) {
            // [Lógica de Rollback]
            if (conn != null) {
                conn.rollback();
            }
            throw e;

        } finally {
            // [Lógica de cierre de conexión]
            if (conn != null) {
                conn.setAutoCommit(true);
                conn.close();
            }
        }
        return success;
    }

    /**
     * Ejemplo de LECTURA de FKs.
     * Este método buscaría un préstamo por ID.
     */
    public Prestamo buscarPorId(int id) throws SQLException {
        String sql = "SELECT id, id_socio, isbn_libro, fecha_prestamo, estado FROM Prestamo WHERE id = ?";
        Prestamo prestamo = null;

        try (Connection conn = Database.getConexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    prestamo = new Prestamo();
                    prestamo.setId(rs.getInt("id"));

                    // --- MANEJO DE CLAVES FORÁNEAS (FK) EN LECTURA ---

                    // 1. FK: id_socio (se lee como un entero)
                    prestamo.setIdSocio(rs.getInt("id_socio"));

                    // 2. FK: isbn_libro (se lee como una cadena)
                    prestamo.setIsbnLibro(rs.getString("isbn_libro"));

                    // --- OTROS CAMPOS ---
                    if (rs.getDate("fecha_prestamo") != null) {
                        prestamo.setFechaPrestamo(rs.getDate("fecha_prestamo").toLocalDate());
                    }
                    prestamo.setEstado(rs.getString("estado"));
                }
            }
        }
        return prestamo;
    }
}

