package com.codeup.domain;

public class Bicicleta implements Vehiculos{

    private String marca;
    private String modelo;
    private String placa;
    private boolean disponible;

    public Bicicleta(String marca, String modelo, String placa, boolean disponible) {
        this.disponible = disponible;
        this.placa = placa;
        this.modelo = modelo;
        this.marca = marca;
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
