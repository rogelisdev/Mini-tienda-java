package com.codeup.service;

import com.codeup.dao.PrestamoDAO;
import com.codeup.domain.Prestamo;

import java.time.LocalDate;

public class PrestamosService {
    private final PrestamoDAO prestamoDAO;

    // Inyección de dependencia simple (constructor)
    public PrestamosService(PrestamoDAO prestamoDAO) {
        this.prestamoDAO = prestamoDAO;
    }

    /**
     * Procesa la solicitud de préstamo, aplica validaciones y llama a la transacción DAO.
     * @param idSocio ID del socio.
     * @param isbnLibro ISBN del libro.
     * @return Mensaje de éxito o error.
     * @throws Exception Si la transacción falla o alguna validación de negocio no se cumple.
     */
    public String solicitarPrestamo(int idSocio, String isbnLibro) throws Exception {

        // 1. VALIDACIÓN: Datos de entrada básicos
        if (idSocio <= 0 || isbnLibro == null || isbnLibro.trim().isEmpty()) {
            throw new IllegalArgumentException("Datos de socio o libro inválidos.");
        }

        // 2. Crear el objeto Préstamo con datos iniciales
        Prestamo nuevoPrestamo = new Prestamo(
                idSocio,
                isbnLibro,
                LocalDate.now(), // Fecha de hoy
                "ACTIVO"          // Estado inicial
        );

        try {
            // 3. Llamada al DAO para ejecutar la transacción.
            // La validación de STOCK y SOCIO ACTIVO se realiza DENTRO del método DAO transaccional
            // para asegurar que las verificaciones y la actualización del stock sean atómicas.
            boolean exitoso = prestamoDAO.registrarPrestamo(nuevoPrestamo);

            if (exitoso) {
                return "Préstamo registrado con éxito. ID de Préstamo: " + nuevoPrestamo.getId();
            } else {
                // Esto es poco probable si el DAO maneja bien el commit/rollback, pero es buena práctica.
                return "Error desconocido al registrar el préstamo.";
            }
        } catch (RuntimeException e) {
            // Capturamos excepciones de NEGOCIO lanzadas por el DAO (ej. Stock insuficiente, Socio inactivo).
            // La capa de interfaz (vista) capturará esta excepción y mostrará el mensaje.
            throw e;
        } catch (Exception e) {
            // Capturamos excepciones de la DB (SQL)
            throw new Exception("Error de sistema o base de datos al registrar préstamo: " + e.getMessage(), e);
        }
    }
}
