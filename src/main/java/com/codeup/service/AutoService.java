package com.codeup.service;

import com.codeup.database.AutoDAO;
import com.codeup.domain.Auto;

import javax.swing.*;

public class AutoService {

    /*-------------- AGREGAR AUTO ------- verificar si agrega automaticamente o se tiene que escribir

    AutoDAO auto = new AutoDAO();

    Auto add = new Auto("AUTO", "MUSTANG", "2007", "36SDC1", false);

        auto.crearAuto(add);*/




    /* ------------BUSCAR POR ID pero arreglar conversion de nombre -----------------

    AutoDAO service = new AutoDAO();

    Integer id = Integer.parseInt(JOptionPane.showInputDialog("Ingrese ID: "));
        if(id <= 0 ){
        throw new IllegalArgumentException("ERROR: ID no puede ser igual o menor a 0");
    }

    Auto filtar = service.buscarAuto(id);

        JOptionPane.showMessageDialog(null, "Producto encontrado: " + filtar.getTipo() +  " " + filtar.getMarca() + " " + filtar.getModelo() + " " + filtar.getPlaca() + " " + filtar.isDisponible());
*/


    /* ----------LISTAR AUTOS por autos y sus ids ---------

    AutoDAO service = new AutoDAO();
        List<Auto> autos = service.listarAutos();

        StringBuilder sb = new StringBuilder();
        sb.append("----------AUTOS----------\n\n");
        for (int i = 0; i < autos.size(); i++) {
            sb.append(autos.get(i)).append("\n\n");
        }

        JOptionPane.showMessageDialog(null, sb.toString());
    */

    /* ---------- ACTUALIZAR POR ID ------------------
      AutoDAO service = new AutoDAO();

        try {
            Integer id = Integer.parseInt(JOptionPane.showInputDialog("Ingrese id para actualizar: "));
            Auto auto = service.buscarAuto(id);

            auto.setMarca(JOptionPane.showInputDialog("Ingrese nombre de la marca: "));
            auto.setModelo(JOptionPane.showInputDialog("Ingrese tipo de modelo: "));
            auto.setPlaca(JOptionPane.showInputDialog("Ingrese el nro de placa: "));
            auto.setDisponible(Boolean.parseBoolean(JOptionPane.showInputDialog("true/false para disponibilidad: ")));

            boolean update = service.ActualizarAuto(auto);

            if(update){
                JOptionPane.showMessageDialog(null, "ACTUALIZADO CORRECTAMENTE");
            } else {
                JOptionPane.showMessageDialog(null, "ERROR: NO SE PUDO ACTUALIZAR");
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }

    }
    * */


}
