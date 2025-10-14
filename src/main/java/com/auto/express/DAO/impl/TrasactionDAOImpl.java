package com.auto.express.DAO.impl;

public class TrasactionDAOImpl {

   /* package com.autopartes.dao;

    public class TransactionDAOImpl implements TransactionDAO {

       /* private final ProductDAOImpl productDAO = new ProductDAOImpl();

        @Override
        public boolean registrarventa(Transaction transaction) throws Exception {
            // Cambié el tipo de retorno para reflejar el éxito y la firma para incluir 'throws Exception'
            // para manejar RuntimeException y SQLException de manera más limpia en la capa superior.

            Connection conn = null; // Declaramos fuera del try-with-resources para manejar el rollback en el catch
            boolean activo = false;

            // SQL para actualizar stock (requiere una columna 'sku_producto' en Transaction, ajustado por tu modelo previo)
            String sqlUpdateStock = "UPDATE Producto SET stock_disponible = ? WHERE sku = ?";
            // SQL para insertar la venta
            String sqlInsertVenta = "INSERT INTO Venta (id_proveedor, sku_producto, cantidad, fecha_venta, estado) VALUES (?, ?, ?, ?, ?)";

            try {
                conn = ConnectionDB.getConnection();

                // 🔒 PASO 1: INICIAR TRANSACCIÓN - Desactivar auto-commit
                conn.setAutoCommit(false);

                // --- 1. VALIDACIÓN Y PREPARACIÓN DE STOCK ---

                // *CORRECCIÓN 1: Usar skuProducto, no el ID autogenerado de la Venta para buscar el producto.*
                // Asumo que tienes un método buscarPorSku que acepta la conexión.
                Product actual = productDAO.buscarPorSku(conn, transaction.getSkuProducto());

                if (actual == null) {
                    // Validación: Producto no encontrado
                    throw new RuntimeException("Error de Negocio: Producto con SKU " + transaction.getSkuProducto() + " no encontrado.");
                }

                int cantidadVendida = transaction.getCantidad(); // Usar getCantidad en lugar de getStock (más claro)
                int nuevaCantidad = actual.getStockDisponible() - cantidadVendida;

                if (nuevaCantidad < 0) {
                    // Validación: Stock insuficiente
                    throw new RuntimeException("Error de Stock: Solo hay " + actual.getStockDisponible() + " disponible. Solicitud: " + cantidadVendida);
                }

                // --- 2. ACTUALIZAR STOCK (dentro de la transacción) ---

                // *CORRECCIÓN 2: Usar PreparedStatement para la actualización de stock.*
                try (PreparedStatement psUpdate = conn.prepareStatement(sqlUpdateStock)) {
                    psUpdate.setInt(1, nuevaCantidad);
                    psUpdate.setString(2, transaction.getSkuProducto()); // Usar el SKU para el WHERE
                    psUpdate.executeUpdate();
                }

                // --- 3. INSERTAR EL REGISTRO DE VENTA ---

                // *CORRECCIÓN 3: Usar PreparedStatement para la inserción de Venta.*
                try (PreparedStatement psInsert = conn.prepareStatement(sqlInsertVenta, Statement.RETURN_GENERATED_KEYS)) {

                    // Mapeo de Instant a java.sql.Timestamp
                    Timestamp fechaSQL = Timestamp.from(transaction.getFechaVenta() == null ? Instant.now() : transaction.getFechaVenta());

                    // *CORRECCIÓN 4: Mapear todos los campos correctamente.*
                    psInsert.setInt(1, transaction.getIdProveedor());
                    psInsert.setString(2, transaction.getSkuProducto());
                    psInsert.setInt(3, cantidadVendida);
                    psInsert.setTimestamp(4, fechaSQL);
                    psInsert.setString(5, transaction.getEstado());

                    psInsert.executeUpdate();

                    // Recuperar ID (opcional pero recomendado)
                    try (ResultSet rs = psInsert.getGeneratedKeys()) {
                        if (rs.next()) {
                            transaction.setId(rs.getInt(1));
                        }
                    }
                }

                // 🌟 PASO 4: COMMIT si todo fue exitoso
                conn.commit();
                activo = true;

            } catch (SQLException | RuntimeException e) {

                // 🚨 PASO 5: ROLLBACK si hubo cualquier excepción (SQL o Negocio)
                if (conn != null) {
                    try {
                        System.err.println("Transacción fallida. Realizando Rollback...");
                        conn.rollback();
                    } catch (SQLException rb) {
                        System.err.println("Error grave al intentar rollback: " + rb.getMessage());
                    }
                }
                // *CORRECCIÓN 6: Relanzar la excepción para manejo en la Interfaz/Log (Parte 3/4)*
                throw e;

            } finally {
                // 6. RESTAURAR auto-commit y Cerrar conexión
                if (conn != null) {
                    try {
                        conn.setAutoCommit(true);
                        conn.close();
                    } catch (SQLException close) {
                        System.err.println("Error al cerrar conexión: " + close.getMessage());
                    }
                }
            }
            return activo;
        }

        // El método buscarPorId se implementa de forma similar a como se hizo en VentaDAO (Lectura de FKs)
        @Override
        public Transaction buscarPorid(int id) {
            // Implementación...
            return null;
        }
    } */











    /* // En ProductDAOImpl.java
    public Product buscarPorSku(Connection conn, String sku) throws SQLException {
        String sql = "SELECT stock_disponible FROM Producto WHERE sku = ?";
        Product producto = null;

        // NOTA: Usar el 'conn' recibido, NO cerrarlo, NO usar ConnectionDB.getConnection()
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, sku);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    // Aquí deberías crear y llenar el objeto Product (al menos el stock disponible)
                    producto = new Product();
                    producto.setStockDisponible(rs.getInt("stock_disponible"));
                    // ... llenar otros campos necesarios (ej. sku)
                }
            }
        }
        return producto;
    } */
}
