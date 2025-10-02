package com.codeup.academico.domain;

public class Estudiantes {
    private int id;
    private String nombre;
    private int edad;


    public Estudiantes(){}

    public Estudiantes(String nombre, int edad) {
        if (nombre == null || nombre.trim().isEmpty()) {
            throw new IllegalArgumentException("Nombre requerido");
        }
        if (edad < 16) {
            throw new IllegalArgumentException("Edad debe ser mayor a 16");
        }
        this.nombre = nombre;
        this.edad = edad;

    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }

    public static Estudiantes fromCSV(String linea) throws IllegalArgumentException {
        String[] partes = linea.split(",");
        if (partes.length != 6) throw new IllegalArgumentException("Formato incorrecto de CSV");

        try {
            String id = partes[0].trim();
            String nombre = partes[1].trim();
            int edad = Integer.parseInt(partes[2].trim());


            return new Estudiantes(nombre, edad);

        } catch (Exception e) {
            throw new IllegalArgumentException("Datos inválidos en CSV: " + e.getMessage());
        }
    }



    public String toString(){

        return "ID: " + this.id + " Nombre: " + this.nombre + " Edad: " + this.edad;
    }



}

