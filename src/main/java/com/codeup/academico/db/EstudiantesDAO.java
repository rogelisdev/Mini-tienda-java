package com.codeup.academico.db;

import com.codeup.academico.domain.Estudiantes;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class EstudiantesDAO {

    public void guardarEstudiantes(Estudiantes estudiantes) {
        String sql = "INSERT INTO estudiantes (nombre, edad) VALUES (?,?)";
        try (Connection conn = DB.getConexion();
             PreparedStatement ps = conn.prepareStatement(sql);
        ) {
            ps.setString(1, estudiantes.getNombre());
            ps.setInt(2, estudiantes.getEdad());

            int filas = ps.executeUpdate();
            if (filas > 0) {
                System.out.println("Estudiantes agregados exitosamente");
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public Estudiantes buscarEstudiante(int id) {
        String sql = "SELECT * FROM estudiantes WHERE id_estudiantes = ?";
        Estudiantes est = null;
        try (Connection conn = DB.getConexion();
             PreparedStatement ps = conn.prepareStatement(sql);
        ) {
            ps.setInt(1, id);


            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    String nombre = rs.getString("nombre");
                    int edad = rs.getInt("edad");
                    est = new Estudiantes(nombre, edad);
                    est.setId(rs.getInt("id_estudiantes"));

                    return est;
                }
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return null;
    }

    public List<Estudiantes> ListarEstudiantes() {
        String sql = "SELECT * FROM estudiantes";
        List<Estudiantes> array = new ArrayList<>();
        try (Connection conn = DB.getConexion();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                int id = rs.getInt("id_estudiantes");
                String nombre = rs.getString("nombre");
                int edad = rs.getInt("edad");

                Estudiantes estudiantes = new Estudiantes(nombre, edad);
                estudiantes.setId(id);
                array.add(estudiantes);
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return array;

    }

    public boolean ActualizarEstudiante(Estudiantes estudiantes){
        String sql = "UPDATE estudiantes SET nombre = ?, edad = ? WHERE id_estudiantes = ?";
        try(Connection conn = DB.getConexion();
        PreparedStatement ps = conn.prepareStatement(sql);){

            ps.setString(1, estudiantes.getNombre());
            ps.setInt(2, estudiantes.getEdad());
            ps.setInt(3, estudiantes.getId());

            int fila = ps.executeUpdate();
            if(fila > 0){
                System.out.println("Estudiante actualizado");
                return true;
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }


        return false;
    }

    public void EliminarEstudiante(int id){
        String sql = "DELETE FROM estudiantes WHERE id_estudiantes = ?";
        try(Connection conn = DB.getConexion();
        PreparedStatement ps = conn.prepareStatement(sql);
        ){
            ps.setInt(1, id);

            int fila = ps.executeUpdate();
            if(fila > 0){
                System.out.println("Estudiante eliminado correctamente");
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}
