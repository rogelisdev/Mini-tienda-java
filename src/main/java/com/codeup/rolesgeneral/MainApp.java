package com.codeup.rolesgeneral;

public class MainApp {

    private static final UsuarioDAO usuarioDAO = new UsuarioDAO();

    public static void main(String[] args) {
        mostrarLogin();
    }

    // --- A. LOGIN CON JOPTIONPANE ---
    private static void mostrarLogin() {
        Usuario usuarioLogueado = null;

        while (usuarioLogueado == null) {
            String user = JOptionPane.showInputDialog(null, "Usuario:", "Login", JOptionPane.QUESTION_MESSAGE);
            if (user == null) { System.exit(0); return; } // Salir si cancela

            String pass = JOptionPane.showInputDialog(null, "Contraseña:", "Login", JOptionPane.QUESTION_MESSAGE);
            if (pass == null) { System.exit(0); return; } // Salir si cancela

            usuarioLogueado = usuarioDAO.iniciarSesion(user.trim(), pass.trim());

            if (usuarioLogueado != null) {
                JOptionPane.showMessageDialog(null,
                        "Bienvenido, " + usuarioLogueado.getNombreUsuario() + " (" + usuarioLogueado.getRol().getDescripcion() + ")",
                        "LOGIN EXITOSO",
                        JOptionPane.INFORMATION_MESSAGE);
                mostrarMenuPrincipal(usuarioLogueado);
            } else {
                JOptionPane.showMessageDialog(null, "Credenciales incorrectas.", "ERROR", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    // --- B. MENÚ FUNCIONAL CON CONTROL DE ROLES ---
    private static void mostrarMenuPrincipal(Usuario usuario) {
        Rol rol = usuario.getRol();

        // Opciones comunes
        StringBuilder menu = new StringBuilder();
        menu.append("1. Consultar Catálogo\n");

        // Opciones para EMPLEADO y ADMIN
        if (rol == Rol.ADMIN || rol == Rol.EMPLEADO) {
            menu.append("2. Gestión de Productos (CRUD)\n");
            menu.append("3. Registrar Venta/Préstamo (Transacción)\n");
        }

        // Opciones solo para ADMIN
        if (rol == Rol.ADMIN) {
            menu.append("4. Gestión de Usuarios y Roles\n");
            menu.append("5. Generar Reportes Financieros (CSV)\n");
        }

        // Opciones para INVITADO y ADMIN
        if (rol == Rol.INVITADO) {
            // Opciones especiales, por ejemplo, solo ver datos
            menu.append("6. Ver Historial de Movimientos\n");
        }

        menu.append("\n0. Cerrar Sesión");

        String input = "";
        do {
            input = JOptionPane.showInputDialog(null,
                    "Menú Principal (" + rol.getDescripcion() + ")\n\n" + menu.toString(),
                    "SISTEMA DE GESTIÓN",
                    JOptionPane.PLAIN_MESSAGE);

            if (input == null || "0".equals(input)) {
                break; // Sale del menú
            }

            ejecutarOpcion(input, rol);

        } while (true); // Loop infinito hasta que se seleccione '0'
    }

    // --- C. EJECUCIÓN CON VALIDACIÓN DE ROL ---
    private static void ejecutarOpcion(String opcion, Rol rol) {
        switch (opcion) {
            case "1":
                JOptionPane.showMessageDialog(null, "Mostrando Catálogo...");
                break;
            case "2":
            case "3":
                // Opción 2 y 3: Requiere permiso de EMPLEADO o ADMIN
                if (rol == Rol.ADMIN || rol == Rol.EMPLEADO) {
                    JOptionPane.showMessageDialog(null, "Ejecutando " + (opcion.equals("2") ? "CRUD" : "Transacción") + "...");
                } else {
                    mostrarErrorPermiso(opcion, rol);
                }
                break;
            case "4":
            case "5":
                // Opción 4 y 5: Requiere permiso de ADMIN
                if (rol == Rol.ADMIN) {
                    JOptionPane.showMessageDialog(null, "Ejecutando Funcionalidad ADMINISTRATIVA...");
                } else {
                    mostrarErrorPermiso(opcion, rol);
                }
                break;
            case "6":
                // Opción 6: Solo para INVITADO y ADMIN (ejemplo de permiso compuesto)
                if (rol == Rol.INVITADO || rol == Rol.ADMIN) {
                    JOptionPane.showMessageDialog(null, "Mostrando Historial (Lectura)...");
                } else {
                    mostrarErrorPermiso(opcion, rol);
                }
                break;
            default:
                JOptionPane.showMessageDialog(null, "Opción no válida.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private static void mostrarErrorPermiso(String opcion, Rol rol) {
        JOptionPane.showMessageDialog(null,
                "Permiso denegado. El rol " + rol.getDescripcion() + " no puede acceder a la opción " + opcion + ".",
                "ACCESO RESTRINGIDO",
                JOptionPane.ERROR_MESSAGE);
    }
}
