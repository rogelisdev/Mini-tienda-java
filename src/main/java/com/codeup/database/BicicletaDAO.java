package com.codeup.database;

import com.codeup.domain.Bicicleta;
import com.codeup.domain.Vehiculos;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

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
}
