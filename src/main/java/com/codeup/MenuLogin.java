package com.codeup;

import javax.swing.*;

public class MenuLogin {

    // Instancia de DAOs y Servicios
    private static final UsuarioDAO usuarioDAO = new UsuarioDAO();
    private static final PrestamoService prestamoService = new PrestamoService(new PrestamoDAO());

    public static void main(String[] args) {
        mostrarLogin();
    }

    // --- LÓGICA DE LOGIN ---

    private static void mostrarLogin() {
        Usuario usuarioLogueado = null;
        while (usuarioLogueado == null) {

            String user = JOptionPane.showInputDialog(null, "Ingrese Usuario:", "LibroNova - LOGIN", JOptionPane.QUESTION_MESSAGE);
            if (user == null) { System.exit(0); return; } // Salir si cancela

            String pass = JOptionPane.showInputDialog(null, "Ingrese Contraseña:", "LibroNova - LOGIN", JOptionPane.QUESTION_MESSAGE);
            if (pass == null) { System.exit(0); return; } // Salir si cancela

            try {
                // Simulación de inicio de sesión
                usuarioLogueado = usuarioDAO.iniciarSesion(user, pass);

                if (usuarioLogueado != null) {
                    JOptionPane.showMessageDialog(null, "Bienvenido, " + usuarioLogueado.getNombreUsuario() +
                                    " (" + usuarioLogueado.getRol() + ")",
                            "LOGIN EXITOSO", JOptionPane.INFORMATION_MESSAGE);
                    mostrarMenuPrincipal(usuarioLogueado);
                    // Si el menú termina, volver al login
                } else {
                    JOptionPane.showMessageDialog(null, "Credenciales incorrectas.", "ERROR", JOptionPane.ERROR_MESSAGE);
                }
            } catch (Exception e) {
                // Aquí deberías llamar a tu logger (Parte 4)
                JOptionPane.showMessageDialog(null, "Error de conexión o sistema. Consulte logs.",
                        "ERROR FATAL", JOptionPane.ERROR_MESSAGE);
                // Por si falla la DB o el sistema
                break;
            }
        }
    }

    // --- MENÚ PRINCIPAL Y CONTROL DE ROLES ---

    private static void mostrarMenuPrincipal(Usuario usuario) {
        String rol = usuario.getRol(); // EJ: "ADMIN" o "EMPLEADO"
        String opcionesAdmin = "\n4. Gestión de Usuarios\n5. Exportar Reportes (CSV)";
        String opcionesEmpleado = "1. Gestión de Libros\n2. Gestión de Socios\n3. Registrar Préstamo/Devolución\n";
        String menu = opcionesEmpleado + ("ADMIN".equals(rol) ? opcionesAdmin : "") + "\n0. Cerrar Sesión";

        String input = "";
        do {
            input = JOptionPane.showInputDialog(null,
                    "Menú Principal (" + rol + ")\n\n" + menu,
                    "LibroNova", JOptionPane.PLAIN_MESSAGE);

            if (input == null || "0".equals(input)) {
                break; // Sale del loop y vuelve al login o termina
            }

            // Ejecución de la lógica
            switch (input) {
                case "1": case "2": // CRUDs de Libros y Socios
                    JOptionPane.showMessageDialog(null, "Abriendo CRUD: Opción " + input);
                    break;
                case "3":
                    mostrarMenuPrestamo(); // Lógica de Préstamo (siguiente paso)
                    break;
                case "4": case "5":
                    if ("ADMIN".equals(rol)) {
                        JOptionPane.showMessageDialog(null, "Abriendo Funcionalidad ADMIN: Opción " + input);
                    } else {
                        JOptionPane.showMessageDialog(null, "Permiso Denegado.", "ERROR", JOptionPane.ERROR_MESSAGE);
                    }
                    break;
                default:
                    JOptionPane.showMessageDialog(null, "Opción no válida.", "ERROR", JOptionPane.ERROR_MESSAGE);
            }

        } while (input != null && !"0".equals(input));
    }

    // --- LÓGICA DE REGISTRO DE PRÉSTAMO (El Paso Crítico) ---

    private static void mostrarMenuPrestamo() {
        String isbn = JOptionPane.showInputDialog(null, "Ingrese ISBN del Libro:", "Registrar Préstamo", JOptionPane.QUESTION_MESSAGE);
        if (isbn == null) return;

        String idSocioStr = JOptionPane.showInputDialog(null, "Ingrese ID del Socio:", "Registrar Préstamo", JOptionPane.QUESTION_MESSAGE);
        if (idSocioStr == null) return;

        try {
            int idSocio = Integer.parseInt(idSocioStr);

            // 🚨 VALIDACIÓN: Llama al servicio, que internamente hace la Transacción y las Validaciones
            String resultado = prestamoService.solicitarPrestamo(idSocio, isbn.trim());

            // Éxito:
            JOptionPane.showMessageDialog(null, resultado, "PRÉSTAMO EXITOSO", JOptionPane.INFORMATION_MESSAGE);

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "El ID del Socio debe ser un número válido.", "ERROR DE ENTRADA", JOptionPane.ERROR_MESSAGE);
        } catch (RuntimeException e) {
            // 🚨 VALIDACIÓN DE NEGOCIO: Captura errores de Stock Insuficiente o Socio Inactivo
            JOptionPane.showMessageDialog(null, e.getMessage(), "ERROR DE NEGOCIO", JOptionPane.WARNING_MESSAGE);
            // Aquí también deberías loguear la excepción
        } catch (Exception e) {
            // 🚨 ERROR DE SISTEMA: Captura errores de DB (SQL) o fallas de código.
            JOptionPane.showMessageDialog(null, "Fallo grave en el sistema. Operación revertida: " + e.getMessage(),
                    "ERROR DE SISTEMA", JOptionPane.ERROR_MESSAGE);
            // Loguear la excepción completa con StackTrace (Parte 4)
        }
    }
}
}
