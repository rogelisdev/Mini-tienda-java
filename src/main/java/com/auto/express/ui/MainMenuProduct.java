package com.auto.express.ui;

import javax.swing.*;

public class MainMenuProduct {
    private final ProductUI productUI;

    public MainMenuProduct() {
        this.productUI = new ProductUI();
    }

    public void showMenu() {
        while (true) {
            String[] options = {
                    "Agregar Producto",
                    "Mostrar Todos los Productos",
                    "Actualizar Producto",
                    "Eliminar Producto",
                    "Buscar Producto por ID",
                    "Importar Productos desde CSV",
                    "Exportar Productos a CSV",
                    "Salir"
            };

            String choice = (String) JOptionPane.showInputDialog(
                    null,
                    "Seleccione una opción:",
                    "Menú de Gestión de Productos",
                    JOptionPane.PLAIN_MESSAGE,
                    null,
                    options,
                    options[0]
            );

            if (choice == null || choice.equals("Salir")) {
                JOptionPane.showMessageDialog(null, "¡Gracias por usar el sistema!", "Salir", JOptionPane.INFORMATION_MESSAGE);
                break;
            }

            switch (choice) {
                case "Agregar Producto":
                    productUI.addProduct();
                    break;
                case "Mostrar Todos los Productos":
                    productUI.showAllProducts();
                    break;
                case "Actualizar Producto":
                    productUI.updateProduct();
                    break;
                case "Eliminar Producto":
                    productUI.deleteProduct();
                    break;
                case "Buscar Producto por ID":
                    productUI.findProductById();
                    break;
                case "Importar Productos desde CSV":
                    productUI.importProductFromCSV();
                    break;
                case "Exportar Productos a CSV":
                    productUI.exportProductToCSV();
                    break;
            }
        }
    }
}
