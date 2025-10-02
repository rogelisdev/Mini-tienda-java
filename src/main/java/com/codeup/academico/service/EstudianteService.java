package com.codeup.academico.service;

import com.codeup.academico.db.EstudiantesDAO;
import com.codeup.academico.domain.Estudiantes;

import javax.swing.*;
import java.util.ArrayList;
import java.util.List;

public class EstudianteService {
    public void AgregarEstudiantes(){

        String nombre= JOptionPane.showInputDialog("Ingrese el nombre");
        if(nombre == null || nombre.trim().isEmpty()){
            JOptionPane.showMessageDialog(null, "Campo nombre no puede estar vacio.");
            return;
        }
        Integer edad= Integer.parseInt(JOptionPane.showInputDialog("Ingrese la edad"));
        if(edad < 16){
            JOptionPane.showMessageDialog(null, "Edad debe ser mayor a 16 años");
            return;
        }

        EstudiantesDAO est = new EstudiantesDAO();
        Estudiantes estudiantes = new Estudiantes(nombre,edad);



        est.guardarEstudiantes(estudiantes);
    }

    public void BuscarEstudianteID(){
        EstudiantesDAO est = new EstudiantesDAO();
        Integer id = Integer.parseInt(JOptionPane.showInputDialog("Ingrese ID del estudiante: "));
        if(id <= 0){
            JOptionPane.showMessageDialog(null, "El ID no puede ser menor a 1");
            return;
        }

        Estudiantes filtrar = est.buscarEstudiante(id);

        JOptionPane.showMessageDialog(null, "Estudiante encontrado: "+ "ID: " + filtrar.getId() + " " + filtrar.getNombre() + " " + filtrar.getEdad());
    }

    public void ListarEstudiantesPorID(){
        EstudiantesDAO est = new EstudiantesDAO();

        List<Estudiantes> list = est.ListarEstudiantes();

        StringBuilder sb = new StringBuilder();
        sb.append("-- listas de estudiantes ---\n");
        for(int i = 0; i < list.size(); i++){
           sb.append(list.get(i)).append("\n");

        }
        JOptionPane.showMessageDialog(null, sb.toString());


    }

    public void ActualizarEstudiante(){

        ListarEstudiantesPorID();

        EstudiantesDAO est = new EstudiantesDAO();

       try {
           Integer id = Integer.parseInt(JOptionPane.showInputDialog("Ingrese id de estudiante para actualizar"));

           Estudiantes filtrar = est.buscarEstudiante(id);

           filtrar.setNombre(JOptionPane.showInputDialog("Ingrese nuevo nombre: "));
           filtrar.setEdad(Integer.parseInt(JOptionPane.showInputDialog("Ingrese nueva edad: ")));

        boolean update = est.ActualizarEstudiante(filtrar);

        if(update){
            JOptionPane.showMessageDialog(null, "ESTUDIANTE ACTUALIZADO SATISFACTORIAMENTE");
        } else {
            JOptionPane.showMessageDialog(null, "ERROR: NO SE PUDO ACTUALIZAR CORRECTAMENTE");
        }


       } catch (Exception e) {
           throw new RuntimeException(e);
       }


    }


    public void EliminarEstudiante(){
        EstudiantesDAO service = new EstudiantesDAO();
        Integer id = Integer.parseInt(JOptionPane.showInputDialog("Ingrese el ID del estudiante para eliminar: "));

        service.EliminarEstudiante(id);

    }
}
