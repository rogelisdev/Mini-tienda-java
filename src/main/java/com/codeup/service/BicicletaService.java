package com.codeup.service;
import com.codeup.dao.BicicletaDAO;
import com.codeup.domain.Bicicleta;

import javax.swing.*;
import java.util.List;

public class BicicletaService {

    public void crearTipoBicicleta() {
        BicicletaDAO service = new BicicletaDAO();

        String regex = "[^A-Za-z]";


        String tipo = JOptionPane.showInputDialog("Ingrese tipo: ");
        if (tipo.equals("BICICLETA".toLowerCase())) {
            JOptionPane.showMessageDialog(null, "Bicicleta ingresada correctamente");
        } else {
            JOptionPane.showMessageDialog(null, "Ingrese solo de tipo: BICICLETA");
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

        Bicicleta bicicleta = new Bicicleta(tipo, marca, modelo, placa);
        service.crearBicicleta(bicicleta);
    }

    public void buscarBicicletaPorID() {
        BicicletaDAO service = new BicicletaDAO();

        int id = Integer.parseInt(JOptionPane.showInputDialog("Ingrese id: "));
        if (id < 0) {
            JOptionPane.showMessageDialog(null, "El id no puede 0");
        }


        Bicicleta filtrar = service.buscarBicicleta(id);


        if (filtrar != null) {
            JOptionPane.showMessageDialog(null, "BICICLETA ENCONTRADA: \n\n"
                    + " marca: " + filtrar.getMarca() + "\n"
                    + " modelo: " + filtrar.getModelo() + "\n"
                    + " placa: " + filtrar.getPlaca() + "\n"
                    + " disponibilidad: " + filtrar.isDisponible());

        } else {
            JOptionPane.showMessageDialog(null, "El id ingresado no coincide con la bicicleta, intente denuevo");
        }
    }

    public void listarBicicletas() {
        BicicletaDAO service = new BicicletaDAO();
        List<Bicicleta> bicicletas = service.listarBicicleta();

        StringBuilder sb = new StringBuilder();
        sb.append("------------------------------------------------BICICLETAS------------------------------------------------\n\n");
        for (int i = 0; i < bicicletas.size(); i++) {
            sb.append(bicicletas.get(i)).append("\n\n");
        }

        JOptionPane.showMessageDialog(null, sb.toString());
    }

    public void actualizarBicicleta() {
        BicicletaDAO service = new BicicletaDAO();

        try {
            listarBicicletas();

            Integer id = Integer.parseInt(JOptionPane.showInputDialog("Ingrese id para actualizar: "));
            Bicicleta bicicleta = service.buscarBicicleta(id);

            bicicleta.setMarca(JOptionPane.showInputDialog("Ingrese nombre de la marca: "));
            bicicleta.setModelo(JOptionPane.showInputDialog("Ingrese tipo de modelo: "));
            bicicleta.setPlaca(JOptionPane.showInputDialog("Ingrese el nro de placa: "));
            bicicleta.setDisponible(Boolean.parseBoolean(JOptionPane.showInputDialog("true/false para disponibilidad: ")));

            boolean update = service.actualizarBicicleta(bicicleta);

            if (update) {
                JOptionPane.showMessageDialog(null, "ACTUALIZADO CORRECTAMENTE");
            } else {
                JOptionPane.showMessageDialog(null, "ERROR: NO SE PUDO ACTUALIZAR");
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }

        listarBicicletas();

    }

    public void eliminarBicicleta() {
        BicicletaDAO service = new BicicletaDAO();
        listarBicicletas();

        Integer id = Integer.parseInt(JOptionPane.showInputDialog("Ingrese ID para eliminar del sistema: "));

        service.eliminarBicicleta(id);

        listarBicicletas();

    }
}
