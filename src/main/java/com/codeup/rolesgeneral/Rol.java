package com.codeup.rolesgeneral;

public enum Rol {
    ADMIN("Administrador"),
    EMPLEADO("Empleado"),
    INVITADO("Solo Lectura"); // Puedes añadir más

    private final String descripcion;

    Rol(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getDescripcion() {
        return descripcion;
    }
}
