package com.codeup.service;

import com.codeup.dao.AutoDAO;
import com.codeup.domain.Auto;

import javax.swing.*;
import java.util.List;

public class AutoService {

    public void crearTipoAuto() {
        AutoDAO service = new AutoDAO();

        String regex = "[^A-Za-z]";


        String tipo = JOptionPane.showInputDialog("Ingrese tipo: ");
        if (tipo.equals("AUTO".toLowerCase())) {
            JOptionPane.showMessageDialog(null, "Auto ingresado correctamente");
        } else {
            JOptionPane.showMessageDialog(null, "Ingrese solo de tipo: AUTO");
            return;
        }


        String marca = JOptionPane.showInputDialog("Ingrese marca: ");
        if (marca == null || marca.trim().isEmpty()) {
            JOptionPane.showMessageDialog(null, "La marca no puede estar vacia");
            return;
        }
        if (marca.matches(regex)) {
            JOptionPane.showMessageDialog(null, "No se permiten numeros ni simbolos.");
            return;
        }

        String modelo = JOptionPane.showInputDialog("Ingrese nro modelo: ");
        if (modelo == null || modelo.trim().isEmpty()) {
            JOptionPane.showMessageDialog(null, "El nro de modelo no puede estar vacio");
            return;
        }

        String placa = JOptionPane.showInputDialog("Ingrese nro placa: ");
        if (placa == null || placa.trim().isEmpty()) {
            JOptionPane.showMessageDialog(null, "El nro de placa no puede estar vacio");
            return;
        }

        Auto auto = new Auto(tipo, marca, modelo, placa);

        service.crearAuto(auto);

    }

    public void buscarAutosPorID() {
        AutoDAO service = new AutoDAO();

        int id = Integer.parseInt(JOptionPane.showInputDialog("Ingrese id: "));
        if (id < 0) {
            JOptionPane.showMessageDialog(null, "El id no puede 0");
        }


        Auto filtrar = service.buscarAuto(id);


        if (filtrar != null) {
            JOptionPane.showMessageDialog(null, "AUTO ENCONTRADO: \n\n"
                    + " marca: " + filtrar.getMarca() + "\n"
                    + " modelo: " + filtrar.getModelo() + "\n"
                    + " placa: " + filtrar.getPlaca() + "\n"
                    + " disponibilidad: " + filtrar.isDisponible());

        } else {
            JOptionPane.showMessageDialog(null, "El id ingresado no coincide con el auto, intente denuevo");
        }

    }

    public void listarAutos(){

        AutoDAO service = new AutoDAO();
        List<Auto> autos = service.listarAutos();

        StringBuilder sb = new StringBuilder();
        sb.append("---------------------------------------------------AUTOS---------------------------------------------------\n\n");
        for (int i = 0; i < autos.size(); i++) {
            sb.append(autos.get(i)).append("\n\n");
        }

        JOptionPane.showMessageDialog(null, sb.toString());

    }

    public void actualizarAuto(){
        AutoDAO service = new AutoDAO();

        try {
            listarAutos();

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

        listarAutos();

    }

    public void eliminarAuto(){
        AutoDAO service = new AutoDAO();
        listarAutos();

        Integer id = Integer.parseInt(JOptionPane.showInputDialog("Ingrese ID para eliminar del sistema: "));

        service.eliminarAuto(id);

        listarAutos();
    }



}
