package com.codeup.domain;

import java.time.LocalDate;

public class Prestamo {
    private int id;
    private int idSocio; // FK: ID del socio que pide el libro
    private String isbnLibro; // FK: ISBN del libro prestado
    private LocalDate fechaPrestamo;
    private LocalDate fechaDevolucion; // Null si no se ha devuelto
    private String estado; // "ACTIVO", "DEVUELTO", "VENCIDO"

    public Prestamo() {}

    public Prestamo(int idSocio, String isbnLibro, LocalDate fechaPrestamo, String estado) {
        this.idSocio = idSocio;
        this.isbnLibro = isbnLibro;
        this.fechaPrestamo = fechaPrestamo;
        this.estado = estado;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getIdSocio() {
        return idSocio;
    }

    public void setIdSocio(int idSocio) {
        this.idSocio = idSocio;
    }

    public String getIsbnLibro() {
        return isbnLibro;
    }

    public void setIsbnLibro(String isbnLibro) {
        this.isbnLibro = isbnLibro;
    }

    public LocalDate getFechaPrestamo() {
        return fechaPrestamo;
    }

    public void setFechaPrestamo(LocalDate fechaPrestamo) {
        this.fechaPrestamo = fechaPrestamo;
    }

    public LocalDate getFechaDevolucion() {
        return fechaDevolucion;
    }

    public void setFechaDevolucion(LocalDate fechaDevolucion) {
        this.fechaDevolucion = fechaDevolucion;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }
}
