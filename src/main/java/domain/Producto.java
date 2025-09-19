/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package domain;

/**
 *
 * @author Coder
 */
public abstract class Producto {
    private String nombre;
    private double precio;
    
    public Producto(String nombre, double precio){
    this.nombre = nombre;
    this.precio = precio;
    }
    
    public abstract String getDescription();
    

    public String getNombre() {
        return nombre;
    }

    public double getPrecio() {
        return precio;
    }
 
}

