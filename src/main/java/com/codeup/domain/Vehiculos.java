package com.codeup.domain;

public interface Vehiculos {
String getTipo();
void acelerar(int kmh);
void frenar();
double calcularCostoUso(double kmRecorrido);
}
