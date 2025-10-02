package com.codeup.academico;

import com.codeup.academico.db.EstudiantesDAO;
import com.codeup.academico.domain.Estudiantes;
import com.codeup.academico.service.EstudianteService;

import javax.swing.*;
import java.awt.*;
import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        System.out.println("ACADEMIA CODEUP");

        String menu = """
                ACADEMIA CODEUP
                SELECCIONE UNA OPCION VALIDA:
                1. AGREGAR ESTUDIANTE
                2. BUSCAR POR ID
                3. LISTAR ESTUDIANTES
                4. ACTUALIZAR ESTUDIANTE
                5. ELIMINAR ESTUDIANTE
                6. SALIR
                
                """;
        EstudianteService service = new EstudianteService();
        int option;
        do {
            option = Integer.parseInt(JOptionPane.showInputDialog(menu));
            try {


                switch (option){
                    case 1:
                        service.AgregarEstudiantes();
                        break;
                    case 2:
                        service.BuscarEstudianteID();
                        break;
                    case 3:
                        service.ListarEstudiantesPorID();
                        break;
                    case 4:
                        service.ActualizarEstudiante();
                        break;
                    case 5:
                        service.EliminarEstudiante();
                        break;
                    case 6:
                        JOptionPane.showMessageDialog(null, "Saliendo del sistema...");
                        break;
                    default:
                        JOptionPane.showMessageDialog(null, "Seleccion invalida");
                        break;
                }
            } catch (HeadlessException e) {
                throw new RuntimeException(e);
            }

        } while (option != 5);
    }
}
