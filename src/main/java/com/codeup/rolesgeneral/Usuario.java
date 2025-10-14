package com.codeup.rolesgeneral;

public class Usuario {
    private int id;
    private String nombreUsuario;
    private String contrasena; // Idealmente encriptada
    private Rol rol; // <-- Aquí se usa la enumeración

    // Constructor vacío y con parámetros
    public Usuario() {
    }

    public Usuario(String nombreUsuario, Rol rol) {
        this.nombreUsuario = nombreUsuario;
        this.rol = rol;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNombreUsuario() {
        return nombreUsuario;
    }

    public void setNombreUsuario(String nombreUsuario) {
        this.nombreUsuario = nombreUsuario;
    }

    public String getContrasena() {
        return contrasena;
    }

    public void setContrasena(String contrasena) {
        this.contrasena = contrasena;
    }

    public Rol getRol() {
        return rol;
    }

    public void setRol(Rol rol) {
        this.rol = rol;
    }
}
