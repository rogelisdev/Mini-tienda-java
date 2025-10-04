package com.codeup.dao;

import com.codeup.database.DBConnection;
import com.codeup.domain.Usuarios;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class UsuariosDAO {
    public void AgregarUsuario(Usuarios usuarios){
        String sql = "INSERT INTO usuarios (nombre, email, telefono) VALUES (?, ?, ?) ";
        try(Connection conn = DBConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);){
            ps.setString(1, usuarios.getNombre());
            ps.setString(2, usuarios.getEmail());
            ps.setString(3, usuarios.getTelefono());

            int fila = ps.executeUpdate();
            if(fila > 0){
                System.out.println("USUARIO AGREGADO");
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public Usuarios buscarUsuario(int id) {
        String sql = "SELECT * usuarios WHERE id = ?";
        Usuarios usuario = null;
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
        ) {
            ps.setInt(1, id);


            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    String nombre = rs.getString("nombre");
                    String email = rs.getString("email");
                    String telefono = rs.getString("telefono");

                    usuario = new Usuarios(nombre, email, telefono);
                    usuario.setId(rs.getInt("id"));

                    return usuario;
                }
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return null;
    }

    public List<Usuarios> listarUsuarios() {
        String sql = "SELECT * FROM usuarios";
        List<Usuarios> array = new ArrayList<>();
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                int id = rs.getInt("id");
                String nombre = rs.getString("nombre");
                String email = rs.getString("email");
                String telefono = rs.getString("telefono");

                Usuarios usuario = new Usuarios(nombre, email, telefono);
                usuario.setId(id);
                array.add(usuario);
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return array;

    }

    public boolean actualizarUsuario(Usuarios user){
        String sql = "UPDATE usuarios SET nombre = ?, email = ?, telefono = ? WHERE id = ?";
        try(Connection conn = DBConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);){

            ps.setString(1, user.getNombre());
            ps.setString(2, user.getEmail());
            ps.setString(3, user.getTelefono());
            ps.setInt(4, user.getId());

            int fila = ps.executeUpdate();
            if(fila > 0){
                System.out.println("Usuario actualizado");
                return true;
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }


        return false;
    }

    public void eliminarUsuario(int id){
        String sql = "DELETE FROM usuarios WHERE id = ?";
        try(Connection conn = DBConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);
        ){
            ps.setInt(1, id);

            int fila = ps.executeUpdate();
            if(fila > 0){
                System.out.println("Usuario eliminado correctamente");
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

}
