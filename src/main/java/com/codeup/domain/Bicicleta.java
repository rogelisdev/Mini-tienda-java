package com.codeup.domain;

public class Bicicleta implements Vehiculos{

    private int id;
    private String tipo;
    private String marca;
    private String modelo;
    private String placa;
    private boolean disponible;

    public Bicicleta(String tipo, String marca, String modelo, String placa) {
        this.tipo = tipo;
        this.disponible = disponible;
        this.placa = placa;
        this.modelo = modelo;
        this.marca = marca;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public String getPlaca() {
        return placa;
    }

    public void setPlaca(String placa) {
        this.placa = placa;
    }

    public boolean isDisponible() {
        return disponible;
    }

    public void setDisponible(boolean disponible) {
        this.disponible = disponible;
    }

    public String toString(){

        return "ID: " + this.id + " Tipo: " + this.tipo + " Marca: " + this.marca + " Modelo: " + this.modelo + " Placa: " + this.placa + " Disponible: " + this.disponible ;
    }

    @Override
    public String getTipo() {
        return "BICICLETA";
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
