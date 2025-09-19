/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.codeup.mini.tienda;

import javax.swing.JOptionPane;
import service.MiniTiendaService;


/**
 *
 * @author Coder
 */
public class MiniTienda {
    public static void main(String[] args) {
       
        MiniTiendaService service = new MiniTiendaService();
        int opcion;
        do {       
            String menu = """
                          -----Menu---- 
                          1.Agregar producto
                          2.Listar producto
                          3.Comprar producto
                          4.Estadisticas
                          5.Buscar producto
                          6.Salir
                          
                          Selecciona una opcion:
                         
                          """;
            
            opcion = Integer.parseInt(JOptionPane.showInputDialog(menu));
            
            switch (opcion) {
                               
                case 1 -> service.agregarProductor();
                   
                case 2-> service.actualizarLista();
                  
                case 3 -> service.comprarProducto();
                    
                case 4 -> service.estadisticasProductos();
                  
                case 5 -> service.BuscarProducto();
                    
                case 6->{ service.mostrarTicketFinal();
                    JOptionPane.showMessageDialog(null, "Gracias por tu compra!");
                }
                default -> JOptionPane.showMessageDialog(null, "Opcion invalida intentalo denuevo");
   
            }
            
        } while (opcion != 6);

    }
}
