package com.codeup.domain;

public class Auto implements Vehiculos{
    private int id;
    private String tipo;
    private String marca;
    private String modelo;
    private String placa;
    private boolean disponible;

    public Auto(String tipo, String marca, String modelo, String placa, boolean disponible) {
       this.tipo = tipo;
        this.modelo = modelo;
        this.placa = placa;
        this.disponible = disponible;
        this.marca = marca;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public boolean isDisponible() {
        return disponible;
    }

    public void setDisponible(boolean disponible) {
        this.disponible = disponible;
    }

    public String getPlaca() {
        return placa;
    }

    public void setPlaca(String placa) {
        this.placa = placa;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public String toString(){

        return "ID: " + this.id + " Tipo: " + this.tipo + " Marca: " + this.marca + " Modelo: " + this.modelo + " Placa: " + this.placa + " Disponible: " + this.disponible;
    }

    @Override
    public String getTipo() {
        return "AUTO";
    }

    @Override
    public void acelerar(int kmh) {

    }

    @Override
    public void frenar() {

    }

    @Override
    public double calcularCostoUso(double kmRecorrido) {
        return 0;
    }
}

