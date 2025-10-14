package com.auto.express.ui;

import javax.swing.*;

public class MainMenuSupplier {
    private final SupplierUI supplierUI;

    public MainMenuSupplier() {
        this.supplierUI = new SupplierUI();
    }

    public void showMenu() {
        while (true) {
            String[] options = {
                    "Agregar Proveedor",
                    "Mostrar Todos los Proveedores",
                    "Actualizar Proveedor",
                    "Eliminar Proveedor",
                    "Buscar Proveedor por ID",
                    "Importar Proveedores desde CSV",
                    "Exportar Proveedores a CSV",
                    "Salir"
            };

            String choice = (String) JOptionPane.showInputDialog(
                    null,
                    "Seleccione una opción:",
                    "Menú de Gestión de Proveedores",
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
                case "Agregar Proveedor":
                    supplierUI.add();
                    break;
                case "Mostrar Todos los Proveedores":
                    //supplierUI.showAllSuppliers();
                    break;
                case "Actualizar Proveedor":
                    //supplierUI.updateSupplier();
                    break;
                case "Eliminar Proveedor":
                    //  supplierUI.deleteSupplier();
                    break;
                case "Buscar Proveedor por ID":
                    //  supplierUI.findSupplierById();
                    break;
                case "Importar Proveedores desde CSV":
                    //  supplierUI.importSupplierFromCSV();
                    break;
                case "Exportar Proveedores a CSV":
                    //  supplierUI.exportSupplierToCSV();
                    break;
            }
        }
    }
}
