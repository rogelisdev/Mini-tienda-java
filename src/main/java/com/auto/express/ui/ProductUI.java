package com.auto.express.ui;

import com.auto.express.DAO.impl.ProductDAOImpl;
import com.auto.express.exception.ProductException;
import com.auto.express.model.Product;
import com.auto.express.service.impl.ProductServiceImpl;
import com.auto.express.util.impl.ProductValidationImpl;

import javax.swing.*;
import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class ProductUI {

    public void addProduct() {
        ProductValidationImpl validation = new ProductValidationImpl();
        ProductDAOImpl dao = new ProductDAOImpl();
        ProductServiceImpl service = new ProductServiceImpl(validation, dao);

        try {

            String code = JOptionPane.showInputDialog("Ingrese codigo del producto: ");
            if (code == null || code.trim().isEmpty()) {
                JOptionPane.showMessageDialog(null, "Entrada cancelada, datos vacios");
                return;
            }
            String name = JOptionPane.showInputDialog("Ingrese nombre del producto: ");
            if (name == null || name.trim().isEmpty()) {
                JOptionPane.showMessageDialog(null, "Entrada cancelada, datos vacios");
                return;
            }
            String description = JOptionPane.showInputDialog("Ingrese descripcion del producto: ");
            if (description == null || description.trim().isEmpty()) {
                JOptionPane.showMessageDialog(null, "Entrada cancelada, datos vacios");
                return;
            }
            int stock = Integer.parseInt(JOptionPane.showInputDialog("Ingrese cantidad del producto: "));
            if (stock <= 0) {
                JOptionPane.showMessageDialog(null, "Entrada cancelada, datos invalidos");
                return;
            }
            double price = Double.parseDouble(JOptionPane.showInputDialog("Ingrese precio del producto: "));
            if (price <= 0) {
                JOptionPane.showMessageDialog(null, "Entrada cancelada, datos invalidos");
                return;
            }

            Product product = new Product(code, name, description, stock, price);
            JOptionPane.showMessageDialog(null, "Registrando producto: " + product);
            service.registerProduct(product);
            JOptionPane.showMessageDialog(null, "Producto agregardo");
        } catch (ProductException e) {
            JOptionPane.showMessageDialog(null, e.getMessage(), "Error de validacion", JOptionPane.WARNING_MESSAGE);
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "Stock and price deben ser numeros validos", "Error", JOptionPane.ERROR_MESSAGE);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error inesperado", e.getMessage(), JOptionPane.ERROR_MESSAGE);
        }
    }

    public void showAllProducts() {
        ProductValidationImpl validation = new ProductValidationImpl();
        ProductDAOImpl dao = new ProductDAOImpl();
        ProductServiceImpl service = new ProductServiceImpl(validation, dao);

        try {
            List<Product> products = service.allProducts();
            if (products.isEmpty()) {
                JOptionPane.showMessageDialog(null, "No hay productos registrados", "Información", JOptionPane.INFORMATION_MESSAGE);
                return;
            }

            StringBuilder message = new StringBuilder("Lista de productos:\n\n");
            for (Product product : products) {
                message.append(String.format("ID: %d, Código: %s, Nombre: %s, Descripción: %s, Stock: %d, Precio: %.2f\n",
                        product.getId(), product.getCode(), product.getName(), product.getDescription(),
                        product.getStock(), product.getPrice()));
            }
            JOptionPane.showMessageDialog(null, message.toString(), "Productos Registrados", JOptionPane.INFORMATION_MESSAGE);
        } catch (ProductException e) {
            JOptionPane.showMessageDialog(null, e.getMessage(), "Error de validación", JOptionPane.WARNING_MESSAGE);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error inesperado: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    public void deleteProduct() {
        ProductValidationImpl validation = new ProductValidationImpl();
        ProductDAOImpl dao = new ProductDAOImpl();
        ProductServiceImpl service = new ProductServiceImpl(validation, dao);

        try {
            String idInput = JOptionPane.showInputDialog("Ingrese ID del producto a eliminar: ");
            if (idInput == null) {
                JOptionPane.showMessageDialog(null, "Entrada cancelada", "Advertencia", JOptionPane.WARNING_MESSAGE);
                return;
            }
            int id = Integer.parseInt(idInput);
            if (id <= 0) {
                JOptionPane.showMessageDialog(null, "ID inválido: debe ser mayor que 0", "Advertencia", JOptionPane.WARNING_MESSAGE);
                return;
            }

            // Confirmar eliminación
            Product product = service.findProductById(id);
            String message = String.format("¿Está seguro de eliminar el producto?\nID: %d\nCódigo: %s\nNombre: %s",
                    product.getId(), product.getCode(), product.getName());
            int confirm = JOptionPane.showConfirmDialog(null, message, "Confirmar Eliminación", JOptionPane.YES_NO_OPTION);
            if (confirm != JOptionPane.YES_OPTION) {
                JOptionPane.showMessageDialog(null, "Eliminación cancelada", "Información", JOptionPane.INFORMATION_MESSAGE);
                return;
            }

            service.deleteProduct(id);
            JOptionPane.showMessageDialog(null, "Producto eliminado exitosamente", "Éxito", JOptionPane.INFORMATION_MESSAGE);
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "ID debe ser un número válido", "Error", JOptionPane.ERROR_MESSAGE);
        } catch (ProductException e) {
            JOptionPane.showMessageDialog(null, e.getMessage(), "Error de validación", JOptionPane.WARNING_MESSAGE);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error inesperado: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    public void updateProduct() {
        ProductValidationImpl validation = new ProductValidationImpl();
        ProductDAOImpl dao = new ProductDAOImpl();
        ProductServiceImpl service = new ProductServiceImpl(validation, dao);

        try {
            String idInput = JOptionPane.showInputDialog("Ingrese ID del producto a actualizar: ");
            if (idInput == null) {
                JOptionPane.showMessageDialog(null, "Entrada cancelada", "Advertencia", JOptionPane.WARNING_MESSAGE);
                return;
            }
            int id = Integer.parseInt(idInput);
            if (id <= 0) {
                JOptionPane.showMessageDialog(null, "ID inválido: debe ser mayor que 0", "Advertencia", JOptionPane.WARNING_MESSAGE);
                return;
            }

            // Buscar el producto para mostrar sus datos actuales
            Product existingProduct = service.findProductById(id);
            String currentData = String.format("Datos actuales del producto:\nID: %d\nCódigo: %s\nNombre: %s\nDescripción: %s\nStock: %d\nPrecio: %.2f",
                    existingProduct.getId(), existingProduct.getCode(), existingProduct.getName(),
                    existingProduct.getDescription(), existingProduct.getStock(), existingProduct.getPrice());
            JOptionPane.showMessageDialog(null, currentData, "Producto Actual", JOptionPane.INFORMATION_MESSAGE);

            // Solicitar nuevos datos
            String code = JOptionPane.showInputDialog("Ingrese nuevo código del producto: ", existingProduct.getCode());
            if (code == null || code.trim().isEmpty()) {
                JOptionPane.showMessageDialog(null, "Entrada cancelada, datos vacíos", "Advertencia", JOptionPane.WARNING_MESSAGE);
                return;
            }
            String name = JOptionPane.showInputDialog("Ingrese nuevo nombre del producto: ", existingProduct.getName());
            if (name == null || name.trim().isEmpty()) {
                JOptionPane.showMessageDialog(null, "Entrada cancelada, datos vacíos", "Advertencia", JOptionPane.WARNING_MESSAGE);
                return;
            }
            String description = JOptionPane.showInputDialog("Ingrese nueva descripción del producto: ", existingProduct.getDescription());
            if (description == null || description.trim().isEmpty()) {
                JOptionPane.showMessageDialog(null, "Entrada cancelada, datos vacíos", "Advertencia", JOptionPane.WARNING_MESSAGE);
                return;
            }
            String stockInput = JOptionPane.showInputDialog("Ingrese nueva cantidad del producto: ", existingProduct.getStock());
            if (stockInput == null) {
                JOptionPane.showMessageDialog(null, "Entrada cancelada", "Advertencia", JOptionPane.WARNING_MESSAGE);
                return;
            }
            int stock = Integer.parseInt(stockInput);
            if (stock <= 0) {
                JOptionPane.showMessageDialog(null, "Entrada cancelada, datos inválidos", "Advertencia", JOptionPane.WARNING_MESSAGE);
                return;
            }
            String priceInput = JOptionPane.showInputDialog("Ingrese nuevo precio del producto: ", existingProduct.getPrice());
            if (priceInput == null) {
                JOptionPane.showMessageDialog(null, "Entrada cancelada", "Advertencia", JOptionPane.WARNING_MESSAGE);
                return;
            }
            double price = Double.parseDouble(priceInput);
            if (price <= 0) {
                JOptionPane.showMessageDialog(null, "Entrada cancelada, datos inválidos", "Advertencia", JOptionPane.WARNING_MESSAGE);
                return;
            }

            // Crear objeto Product actualizado
            Product updatedProduct = new Product(code, name, description, stock, price);
            updatedProduct.setId(id); // Mantener el mismo ID
            service.updateProduct(updatedProduct);
            JOptionPane.showMessageDialog(null, "Producto actualizado exitosamente", "Éxito", JOptionPane.INFORMATION_MESSAGE);
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "ID, stock y precio deben ser números válidos", "Error", JOptionPane.ERROR_MESSAGE);
        } catch (ProductException e) {
            JOptionPane.showMessageDialog(null, e.getMessage(), "Error de validación", JOptionPane.WARNING_MESSAGE);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error inesperado: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    public void findProductById() {
        ProductValidationImpl validation = new ProductValidationImpl();
        ProductDAOImpl dao = new ProductDAOImpl();
        ProductServiceImpl service = new ProductServiceImpl(validation, dao);

        try {
            String idInput = JOptionPane.showInputDialog("Ingrese ID del producto: ");
            if (idInput == null) {
                JOptionPane.showMessageDialog(null, "Entrada cancelada", "Advertencia", JOptionPane.WARNING_MESSAGE);
                return;
            }
            int id = Integer.parseInt(idInput);
            if (id <= 0) {
                JOptionPane.showMessageDialog(null, "ID inválido: debe ser mayor que 0", "Advertencia", JOptionPane.WARNING_MESSAGE);
                return;
            }

            Product product = service.findProductById(id);
            String message = String.format("Producto encontrado:\nID: %d\nCódigo: %s\nNombre: %s\nDescripción: %s\nStock: %d\nPrecio: %.2f",
                    product.getId(), product.getCode(), product.getName(), product.getDescription(), product.getStock(), product.getPrice());
            JOptionPane.showMessageDialog(null, message, "Producto Encontrado", JOptionPane.INFORMATION_MESSAGE);
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "ID debe ser un número válido", "Error", JOptionPane.ERROR_MESSAGE);
        } catch (ProductException e) {
            JOptionPane.showMessageDialog(null, e.getMessage(), "Error de validación", JOptionPane.WARNING_MESSAGE);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error inesperado: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }


    //agregar archivo csv a productos basededatos
    private String escapeCSV(String value) {
        if (value == null) {
            return "";
        }
        if (value.contains(",") || value.contains("\"") || value.contains("\n")) {
            value = value.replace("\"", "\"\"");
            return "\"" + value + "\"";
        }
        return value;
    }

    public void importProductFromCSV() {
        ProductValidationImpl validation = new ProductValidationImpl();
        ProductDAOImpl dao = new ProductDAOImpl();
        ProductServiceImpl service = new ProductServiceImpl(validation, dao);

        // Seleccionar archivo con JFileChooser
        JFileChooser fileChooser = new JFileChooser();
        fileChooser.setDialogTitle("Seleccionar archivo CSV de productos");
        fileChooser.setFileFilter(new javax.swing.filechooser.FileNameExtensionFilter("Archivos CSV", "csv"));

        int result = fileChooser.showOpenDialog(null);
        if (result != JFileChooser.APPROVE_OPTION) {
            JOptionPane.showMessageDialog(null, "No se seleccionó ningún archivo", "Advertencia", JOptionPane.WARNING_MESSAGE);
            return;
        }

        File csvFile = fileChooser.getSelectedFile();
        int importedCount = 0;
        int errorCount = 0;
        List<String> errorMessages = new ArrayList<>(); // Para acumular errores

        try (BufferedReader br = new BufferedReader(new FileReader(csvFile))) {
            String line;
            boolean firstLine = true;
            int lineNumber = 0;

            while ((line = br.readLine()) != null) {
                lineNumber++;
                if (firstLine) {
                    firstLine = false;
                    continue; // Saltar encabezados
                }

                String[] data = line.split(",");
                if (data.length < 5) {
                    errorCount++;
                    errorMessages.add("Línea " + lineNumber + ": Formato inválido (menos de 5 columnas)");
                    continue;
                }

                try {
                    String code = data[0].trim();
                    String name = data[1].trim();
                    String description = data[2].trim();
                    int stock = Integer.parseInt(data[3].trim());
                    double price = Double.parseDouble(data[4].trim());

                    // Validación básica en UI (opcional, ya que ProductValidationImpl debería manejarlo)
                    if (code.isEmpty() || name.isEmpty() || description.isEmpty()) {
                        errorCount++;
                        errorMessages.add("Línea " + lineNumber + ": Código, nombre o descripción vacíos");
                        continue;
                    }
                    if (stock <= 0 || price <= 0) {
                        errorCount++;
                        errorMessages.add("Línea " + lineNumber + ": Stock o precio deben ser mayores a 0");
                        continue;
                    }

                    Product product = new Product(code, name, description, stock, price);
                    System.out.println("Procesando producto: " + product); // Depuración
                    service.registerProduct(product); // Validaciones de ProductValidationImpl se ejecutan aquí
                    importedCount++;
                } catch (NumberFormatException e) {
                    errorCount++;
                    errorMessages.add("Línea " + lineNumber + ": Stock o precio no es un número válido");
                    System.out.println("Error en línea " + lineNumber + ": " + line + " - " + e.getMessage());
                } catch (ProductException e) {
                    errorCount++;
                    errorMessages.add("Línea " + lineNumber + ": " + e.getMessage());
                    System.out.println("Error en línea " + lineNumber + ": " + line + " - " + e.getMessage());
                }
            }

            // Mostrar resumen
            StringBuilder message = new StringBuilder();
            message.append(String.format("Importación completada: %d productos agregados, %d errores.\n", importedCount, errorCount));
            if (!errorMessages.isEmpty()) {
                message.append("\nDetalles de errores:\n");
                for (String error : errorMessages) {
                    message.append(error).append("\n");
                }
            }
            JOptionPane.showMessageDialog(null, message.toString(), "Resultado de Importación",
                    errorCount > 0 ? JOptionPane.WARNING_MESSAGE : JOptionPane.INFORMATION_MESSAGE);

        } catch (IOException e) {
            JOptionPane.showMessageDialog(null, "Error al leer el archivo: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            System.out.println("Error al leer el archivo: " + e.getMessage());
        }
    }
    public void exportProductToCSV() {
        ProductValidationImpl validation = new ProductValidationImpl();
        ProductDAOImpl dao = new ProductDAOImpl();
        ProductServiceImpl service = new ProductServiceImpl(validation, dao);

        // Seleccionar archivo con JFileChooser
        JFileChooser fileChooser = new JFileChooser();
        fileChooser.setDialogTitle("Guardar archivo CSV de productos");
        fileChooser.setFileFilter(new javax.swing.filechooser.FileNameExtensionFilter("Archivos CSV", "csv"));
        fileChooser.setSelectedFile(new File("productos_exportados.csv")); // Nombre por defecto

        int result = fileChooser.showSaveDialog(null);
        if (result != JFileChooser.APPROVE_OPTION) {
            JOptionPane.showMessageDialog(null, "No se seleccionó ningún archivo", "Advertencia", JOptionPane.WARNING_MESSAGE);
            return;
        }

        File csvFile = fileChooser.getSelectedFile();
        // Asegurar extensión .csv
        if (!csvFile.getName().toLowerCase().endsWith(".csv")) {
            csvFile = new File(csvFile.getAbsolutePath() + ".csv");
        }

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(csvFile))) {
            // Escribir encabezados
            writer.write("codigo,nombre,descripcion,stock,precio");
            writer.newLine();

            // Obtener productos
            List<Product> products = service.allProducts();
            int exportedCount = 0;

            // Escribir cada producto
            for (Product product : products) {
                try {
                    String line = String.format("%s,%s,%s,%d,%.2f",
                            escapeCSV(product.getCode()),
                            escapeCSV(product.getName()),
                            escapeCSV(product.getDescription()),
                            product.getStock(),
                            product.getPrice());
                    writer.write(line);
                    writer.newLine();
                    exportedCount++;
                    System.out.println("Exportado producto: " + product); // Depuración
                } catch (Exception e) {
                    System.out.println("Error al exportar producto: " + product + " - " + e.getMessage());
                }
            }

            // Mostrar resumen
            String message = String.format("Exportación completada: %d productos exportados.", exportedCount);
            JOptionPane.showMessageDialog(null, message, "Éxito", JOptionPane.INFORMATION_MESSAGE);

        } catch (IOException e) {
            JOptionPane.showMessageDialog(null, "Error al escribir el archivo: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            System.out.println("Error IO: " + e.getMessage());
        }
    }


}
