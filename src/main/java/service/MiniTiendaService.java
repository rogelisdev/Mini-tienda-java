/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package service;

import domain.Alimento;
import domain.Electrodomestico;
import domain.Producto;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import javax.swing.JOptionPane;

/**
 *
 * @author Coder
 */
public class MiniTiendaService {

    private List<Producto> producto;
    private HashMap<String, Integer> mapeo;
    private double[] arrayPrecio;
    private ArrayList<String> ticket;
    private double totalCompra;

    public MiniTiendaService() {
        producto = new ArrayList<>();
        mapeo = new HashMap<>();
        arrayPrecio = new double[50];
        ticket = new ArrayList<>();
        totalCompra = 0.0;

    }

    public void agregarProductor() {
        try {
            String[] tipos = {"Alimento", "Electrodomestico"};
            String tipoProducto = (String) JOptionPane.showInputDialog(
                    null, "Seleccione un producto",
                    "Tipo de producto",
                    JOptionPane.QUESTION_MESSAGE,
                    null, tipos, tipos[0]);

            if (tipoProducto == null) {
                return;
            }

            String name = JOptionPane.showInputDialog("Ingrese un nombre: ");
            if (name == null && name.isBlank()) {
                JOptionPane.showMessageDialog(null, "El nombre no puede estar vacio");
                return;
            }
            
            String onlyName = "^[a-zA-Zs]*$";
            if(!name.matches(onlyName)){
            JOptionPane.showMessageDialog(null, "No se permiten numeros solo letras.");
            }

            if (mapeo.containsKey(name.toLowerCase())) {
                JOptionPane.showMessageDialog(null, "Error el producto ya existe en el Stock");
                return;
            }

            String precioSt = JOptionPane.showInputDialog("Ingrese el precio: ");

            double precio = Double.parseDouble(precioSt);

            if (precio <= 0) {
                JOptionPane.showMessageDialog(null, "El precio ingresado no puede ser menor a 0.");
                return;
            }

            String StockSt = JOptionPane.showInputDialog("Ingrese cantidad de productos: ");
            int stock = Integer.parseInt(StockSt);

            if (stock <= 0) {
                JOptionPane.showMessageDialog(null, "La cantidad no debe ser menor a 0.");
            }

            Producto productos;

            if (tipoProducto.equals("Alimento")) {
                productos = new Alimento(name, precio);
            } else {
                productos = new Electrodomestico(name, precio);
            }

            //añade productos y stock 
            producto.add(productos);
            mapeo.put(name.toLowerCase(), stock);

            //actualizacion de lista 
            if (producto.size() <= arrayPrecio.length) {
                arrayPrecio[producto.size() - 1] = precio;
            }

            JOptionPane.showMessageDialog(null, "Se agrego el producto correctamente.");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());

        }

    }

    public void actualizarLista() {

        if (producto.isEmpty()) {
            JOptionPane.showMessageDialog(null, "No hay productos en el inventario.");
            return;
        }

        StringBuilder lista = new StringBuilder("-----Inventario-----");

        for (Producto productos : producto) {
            String name = productos.getNombre();
            int cantidad = mapeo.get(name.toLowerCase());

            //Se añade dentro del for
            lista.append("Producto: ").append(name).append("\n")
                    .append("Precio: ").append(String.format("%.2f", productos.getPrecio())).append("\n")
                    .append("Cantidad: ").append(cantidad).append(" unidades\n")
                    .append("Descripcion: ").append(productos.getDescription()).append("\n")
                    .append("-----------\n");
        }

        JOptionPane.showMessageDialog(null, lista.toString());

    }

    public void comprarProducto() {

        if (producto.isEmpty()) {
            JOptionPane.showMessageDialog(null, "No hay productos en el inventario.");
            return;
        }

        try {

            String nombre = JOptionPane.showInputDialog("Ingrese el nombre del producto que desea comprar: ");

            if (nombre == null && nombre.trim().isBlank()) {
                JOptionPane.showMessageDialog(null, "Error, ingresar un nombre valido. ");
                return;
            }

            String nombreLower = nombre.toLowerCase();

            if (!mapeo.containsKey(nombreLower)) {
                JOptionPane.showMessageDialog(null, "Error: Producto no encontrado");
                return;
            }

            int stockActual = mapeo.get(nombreLower);

            if (stockActual == 0) {
                JOptionPane.showMessageDialog(null, "No se encontraron stock en el produnto");
                return;
            }

            String cantidadStr = JOptionPane.showInputDialog("Ingrese la cantidad del producto: ");
            int cantidad = Integer.parseInt(cantidadStr);

            if (cantidad <= 0) {
                JOptionPane.showMessageDialog(null, "La cantidad ingresada no debe ser menor a 0.");
                return;
            }

            if (cantidad > stockActual) {
                JOptionPane.showMessageDialog(null, "Error: Stock insuficiente " + stockActual);
                return;
            }

            //Busca en la lista los productos para obtener el precio 
            Producto productoPrecio = null;

            for (Producto p : producto) {
                if (p.getNombre().equalsIgnoreCase(nombre)) {
                    productoPrecio = p;
                    break;
                }
                }

                if (productoPrecio != null) {
                    mapeo.put(nombre, stockActual - cantidad);

                    double subtotal = productoPrecio.getPrecio() * cantidad;
                    totalCompra += subtotal;

                    String itemTicket = cantidad + "x" + productoPrecio.getNombre() + "- $" + String.format("%.2f", subtotal);

                    ticket.add(itemTicket);

                    //se muestra resultado de la compra realizada
                    String confirmacion = "Compra realizada \n"
                            + "Producto: " + productoPrecio.getNombre() + "\n"
                            + "Cantidad: " + cantidad + "\n"
                            + "Precio unitario: " + String.format("%.2f", productoPrecio.getPrecio()) + "\n"
                            + "Subtotal: " + String.format("%.2f", subtotal) + "\n"
                            + "Cantidad restante: " + mapeo.get(nombreLower);

                    JOptionPane.showMessageDialog(null, confirmacion);
                }

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }

    public void estadisticasProductos() {

        try {

            if (producto.isEmpty()) {
                JOptionPane.showMessageDialog(null, "No hay productos en el inventario.");
                return;
            }
            //variables para productos mas caros y baratos
            Producto masCaro = producto.get(0);
            Producto masBarato = producto.get(0);

            //Recorrer productos para encontrar utilizando for 
            for (Producto p : producto) {
                if (p.getPrecio() > masCaro.getPrecio()) {
                    masCaro = p;
                }

                if (p.getPrecio() < masBarato.getPrecio()) {
                    masBarato = p;
                }
            }

            //calcular el promedio de precios 
            double calcularPromedio = 0;

            for (int i = 0; i < producto.size(); i++) {
                calcularPromedio += arrayPrecio[i];
            }

            calcularPromedio /= producto.size();

            String estadisticas = "Estadisticas \n"
                    + "Total de productos: " + producto.size() + "\n"
                    + "Precio promedio: " + String.format("%.2f", calcularPromedio) + "\n\n"
                    + "PRODUCTO MAS CARO: \n"
                    + "Nombre: " + masCaro.getNombre() + "\n"
                    + "Precio $: " + String.format("%.2f", masCaro.getPrecio()) + "\n"
                    + "Descripcion: " + masCaro.getDescription() + "\n\n"
                    + "PRODUCTO MAS BARATO: \n"
                    + "Nombre: " + masBarato.getNombre() + "\n"
                    + "Precio $: " + String.format("%.2f", masBarato.getPrecio()) + "\n"
                    + "Descripcion: " + masBarato.getDescription();

            JOptionPane.showMessageDialog(null, estadisticas);

        } catch (ArrayIndexOutOfBoundsException e) {
            JOptionPane.showMessageDialog(null, "Problemas con el array de precio");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }

    public void BuscarProducto() {
        if (producto.isEmpty()) {
            JOptionPane.showMessageDialog(null, "No hay productos para buscar.");
            return;
        }
  
            String buscar = JOptionPane.showInputDialog("Ingrese el nombre del producto que desea buscar: ");

            if (buscar == null || buscar.trim().isBlank()) {
                JOptionPane.showMessageDialog(null, "No se encontrado en el sistema, intente denuevo.");
                return;
            }

            StringBuilder resultado = new StringBuilder("Resultado de Busqueda");
            boolean encontrado = false;

            String buscarLower = buscar.toLowerCase();

            for (Producto busqueda : producto) {
                if (busqueda.getNombre().toLowerCase().contains(buscarLower)) {
                    encontrado = true;
                    String nombre = busqueda.getNombre();
                    int cantidad = mapeo.get(nombre.toLowerCase());

                    resultado.append("Producto: ").append(nombre).append("\n")
                            .append("Precio: ").append(String.format("%.2f", busqueda.getPrecio())).append("\n")
                            .append("Cantidad: ").append(cantidad).append("\n")
                            .append("Descripcion: ").append(busqueda.getDescription()).append("\n")
                            .append("---------\n");

                }
            }

            if (!encontrado) {
                resultado.append("No se encontraron productos que coincidad con").append(buscar);
            }
            
            JOptionPane.showMessageDialog(null, resultado.toString());
    }

    public void mostrarTicketFinal() {
        if (producto.isEmpty()) {
            JOptionPane.showMessageDialog(null, "No hay productos para buscar.");
            return;
        }

        StringBuilder ticketCompra = new StringBuilder("Ticket final \n");

        ticketCompra.append("Compras realizadas \n");
        
        for(String item : ticket){
        ticketCompra.append(" ").append(item).append("\n");
        }

        ticketCompra.append("Total final: $").append(String.format("%.2f", totalCompra));
        ticketCompra.append("\n\n Gracias por su compra!");

        JOptionPane.showMessageDialog(null, ticketCompra.toString());

    }

    private void IllegalArgumentException(String message) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

}
