package com.codeup.dao;
import com.codeup.database.DBConnection;
import com.codeup.domain.Auto;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class AutoDAO {

    public void crearAuto(Auto auto){
        String sql = "INSERT INTO vehiculos(tipo, marca, modelo, placa, disponible) VALUES (?,?,?,?,?)";

        try(Connection conn = DBConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);){

            ps.setString(1, auto.getTipo());
            ps.setString(2, auto.getMarca());
            ps.setString(3, auto.getModelo());
            ps.setString(4, auto.getPlaca());
            ps.setBoolean(5, auto.isDisponible());

            int fila = ps.executeUpdate();
            if(fila > 0){
                System.out.println("Auto añadido exitosamente");
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public Auto buscarAuto(int id){
        String sql = "SELECT * FROM vehiculos WHERE tipo IN ('AUTO') AND id = ?";
        Auto auto = null;

        try(Connection conn = DBConnection.getConnection();
        PreparedStatement ps = conn.prepareStatement(sql)){

            ps.setInt(1, id);
            try(ResultSet rs = ps.executeQuery()){
                if(rs.next()){
                    String tipo = rs.getString("tipo");
                    String marca = rs.getString("marca");
                    String modelo = rs.getString("modelo");
                    String placa = rs.getString("placa");


                    auto = new Auto(tipo, marca, modelo, placa);
                    auto.setId(rs.getInt("id"));
                    
                    return auto;
                }
            }
            } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return null;
    }

    public List<Auto> listarAutos(){
        String sql = "SELECT * FROM vehiculos WHERE tipo IN ('AUTO')";
        List<Auto> array = new ArrayList<>();
        try(Connection conn = DBConnection.getConnection();
        PreparedStatement ps = conn.prepareStatement(sql);
        ResultSet rs = ps.executeQuery()){

            while(rs.next()){
                int id = rs.getInt("id");
                String tipo = rs.getString("tipo");
                String marca = rs.getString("marca");
                String modelo = rs.getString("modelo");
                String placa = rs.getString("placa");
                boolean disponible = rs.getBoolean("disponible");

                Auto auto = new Auto(tipo, marca, modelo, placa);
                auto.setId(id);
                auto.setDisponible(disponible);

                array.add(auto);

            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return array;
    }

    public boolean ActualizarAuto(Auto auto){
        String sql = "UPDATE vehiculos SET marca = ?, modelo = ?, placa = ?, disponible = ? WHERE id = ?;";
        try(Connection conn = DBConnection.getConnection();
        PreparedStatement ps = conn.prepareStatement(sql)){
            ps.setString(1,auto.getMarca());
            ps.setString(2, auto.getModelo());
            ps.setString(3, auto.getPlaca());
            ps.setBoolean(4, auto.isDisponible());
            ps.setInt(5, auto.getId());

            int fila = ps.executeUpdate();
            if(fila > 0){
                System.out.println("AUTO ACTUALIZADO");
                return true;
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return false;
    }

    public void eliminarAuto(int id){
        String sql = "DELETE FROM vehiculos WHERE tipo IN ('AUTO') AND id = ?";
        try(Connection conn = DBConnection.getConnection();
        PreparedStatement ps = conn.prepareStatement(sql);){

            ps.setInt(1, id);

            int fila = ps.executeUpdate();
            if(fila > 0){
                System.out.println("Auto eliminado correctamente");
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

    }

}
