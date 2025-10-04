package com.codeup;


import com.codeup.service.BicicletaService;

public class App {
    public static void main(String[] args) {
        System.out.println("ALQUILER DE VEHICULOS RIWI");
        BicicletaService service = new BicicletaService();

        service.eliminarBicicleta();
    }
}
