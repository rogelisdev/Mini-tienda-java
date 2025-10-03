package com.codeup.domain;

public class Usuarios {
    private int id;
    private String nombre;
    private String email;
    private String telefono;
    public Usuarios(String nombre, String email, String telefono){
        if(nombre == null || nombre.trim().isEmpty()){
            throw new IllegalArgumentException("Nombre no puede estar vacio");
        }
        if(email == null || email.trim().isEmpty()){
            throw new IllegalArgumentException("Email no puede estar vacio");
        }
        if(telefono == null || telefono.trim().isEmpty()){
            throw new IllegalArgumentException("Telefono no puede estar vacio");
        }

        this.nombre = nombre;
        this.email = email;
        this.telefono = telefono;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }
}
