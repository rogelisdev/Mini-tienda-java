package com.codeup.service;

import com.codeup.dao.UsuariosDAO;

import javax.swing.*;

public class UsuarioService {

    public void crearUsuario(){
        UsuariosDAO service = new UsuariosDAO();
        String regex = "[^A-Za-z]";

        String nombre = JOptionPane.showInputDialog("Ingrese su nombre: ");
        if(nombre == null || nombre.trim().isEmpty()){
            JOptionPane.showMessageDialog(null, "Nombre no puede estar vacio");
            return;
        }
        if(nombre.matches(regex)){
            JOptionPane.showMessageDialog(null, "El nombre no puede contener numeros ni caracteres especiales");
        }
    }
}
