package com.codeup.service;

import com.codeup.dao.UsuariosDAO;
import com.codeup.domain.Usuarios;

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
            return;
        }

        String email = JOptionPane.showInputDialog("Ingrese su email: ");
        if(email == null || email.trim().isEmpty()){
            JOptionPane.showMessageDialog(null, "El email no puede estar vacio");
            return;
        }

        String telefono = JOptionPane.showInputDialog("Ingrese numero de telefono: ");
        if(telefono == null || telefono.trim().isEmpty()){
            JOptionPane.showMessageDialog(null, "El numero de telefono no puede estar vacio");
        }

        Usuarios usuarios = new Usuarios(nombre, email, telefono);
        service.AgregarUsuario(usuarios);


    }
}
