package com.codeup;


import com.codeup.service.BicicletaService;
import com.codeup.service.UsuarioService;

public class App {
    public static void main(String[] args) {
        System.out.println("ALQUILER DE VEHICULOS RIWI");
        UsuarioService service = new UsuarioService();

        service.crearUsuario();
    }
}
