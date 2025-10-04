package com.codeup.dao;
import com.codeup.database.DBConnection;
import com.codeup.domain.Bicicleta;


import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class BicicletaDAO {

    public void crearBicicleta(Bicicleta bicicleta){
        String sql = "INSERT INTO vehiculos(tipo, marca, modelo, placa, disponible) VALUES (?,?,?,?,?)";

        try(Connection conn = DBConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);){

            ps.setString(1, bicicleta.getTipo());
            ps.setString(2, bicicleta.getMarca());
            ps.setString(3, bicicleta.getModelo());
            ps.setString(4,bicicleta.getPlaca());
            ps.setBoolean(5, bicicleta.isDisponible());

            int fila = ps.executeUpdate();
            if(fila > 0){
                System.out.println("Vehiculo añadido exitosamente");
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public Bicicleta buscarBicicleta(int id){
        String sql = "SELECT * FROM vehiculos WHERE tipo IN ('BICICLETA') AND id = ?";
        Bicicleta bicicleta = null;

        try(Connection conn = DBConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql)){

            ps.setInt(1, id);
            try(ResultSet rs = ps.executeQuery()){
                if(rs.next()){
                    String tipo = rs.getString("tipo");
                    String marca = rs.getString("marca");
                    String modelo = rs.getString("modelo");
                    String placa = rs.getString("placa");
                    boolean disponible = rs.getBoolean("disponible");

                    bicicleta = new Bicicleta(tipo, marca, modelo, placa);
                    bicicleta.setId(rs.getInt("id"));

                    return bicicleta;
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return null;
    }

    public List<Bicicleta> listarBicicleta(){
        String sql = "SELECT * FROM vehiculos WHERE tipo IN ('BICICLETA')";
        List<Bicicleta> array = new ArrayList<>();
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

                Bicicleta bicicleta = new Bicicleta(tipo,marca, modelo,placa);
                bicicleta.setId(id);
                bicicleta.setDisponible(disponible);

                array.add(bicicleta);
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return array;
    }

    public boolean actualizarBicicleta(Bicicleta bicicleta){
        String sql = "UPDATE vehiculos SET marca = ?, modelo = ?, placa = ?, disponible = ? WHERE id = ?;";
        try(Connection conn = DBConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql)){
            ps.setString(1,bicicleta.getMarca());
            ps.setString(2, bicicleta.getModelo());
            ps.setString(3, bicicleta.getPlaca());
            ps.setBoolean(4, bicicleta.isDisponible());
            ps.setInt(5, bicicleta.getId());

            int fila = ps.executeUpdate();
            if(fila > 0){
                System.out.println("BICICLETA ACTUALIZADA");
                return true;
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return false;
    }

    public void eliminarBicicleta(int id){
        String sql = "DELETE FROM vehiculos WHERE tipo IN ('BICICLETA') AND id = ?";
        try(Connection conn = DBConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);){

            ps.setInt(1, id);

            int fila = ps.executeUpdate();
            if(fila > 0){
                System.out.println("Bicleta eliminada correctamente");
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

    }

}
