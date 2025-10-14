package com.codeup.dao;

import com.codeup.db.Database;
import com.codeup.domain.Socio;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class SocioDAO {
    /**
     * Busca un Socio por su ID.
     * Es crucial para la validación de 'socio activo' en PrestamoDAO.
     * Recibe la conexión para ser usado DENTRO de una transacción.
     */
    public Socio buscarPorId(Connection conn, int idSocio) throws SQLException {
        String sql = "SELECT * FROM Socio WHERE id = ?";
        Socio socio = null;

        // Usamos el 'conn' recibido.
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, idSocio);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    socio = new Socio();
                    socio.setId(rs.getInt("id"));
                    socio.setNumSocio(rs.getString("num_socio"));
                    socio.setNombre(rs.getString("nombre"));
                    socio.setApellido(rs.getString("apellido"));
                    // Campo crítico para el préstamo
                    socio.setActivo(rs.getBoolean("activo"));
                }
            }
        }
        return socio;
    }

    // --- Otros métodos CRUD (Opcionales, necesarios para la gestión) ---

    /**
     * Implementación completa del CRUD: Inserta un nuevo socio.
     */
    public void insertar(Socio socio) throws SQLException {
        String sql = "INSERT INTO Socio (num_socio, nombre, apellido, telefono, activo) VALUES (?, ?, ?, ?, ?)";

        try (Connection conn = Database.getConexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, socio.getNumSocio());
            ps.setString(2, socio.getNombre());
            ps.setString(3, socio.getApellido());
            ps.setString(4, socio.getTelefono());
            ps.setBoolean(5, socio.isActivo());

            ps.executeUpdate();
        }
    }
}

