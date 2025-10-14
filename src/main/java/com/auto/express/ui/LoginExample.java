package com.auto.express.ui;

public class LoginExample {}

/* package com.auto.express;

import com.auto.express.dao.UsuarioDAOImpl;
import com.auto.express.model.Usuario;

import javax.swing.JOptionPane;

public class MainApp {

    private static final UsuarioDAOImpl usuarioDAO = new UsuarioDAOImpl();

    public static void main(String[] args) {
        mostrarLogin();
    }

    /**
     * Muestra la interfaz de inicio de sesión.
     */
/*
private static void mostrarLogin() {
    boolean loggedIn = false;
    Usuario usuarioLogueado = null;

    while (!loggedIn) {
        // Solicitar credenciales
        String user = JOptionPane.showInputDialog(null, "Ingrese Usuario:", "AutoPartes Express - LOGIN", JOptionPane.QUESTION_MESSAGE);

        // Si el usuario cancela (o hace clic en cerrar)
        if (user == null) {
            System.exit(0);
            return;
        }

        String pass = JOptionPane.showInputDialog(null, "Ingrese Contraseña:", "AutoPartes Express - LOGIN", JOptionPane.QUESTION_MESSAGE);

        if (pass == null) {
            System.exit(0);
            return;
        }

        try {
            // Llama al DAO para verificar las credenciales
            usuarioLogueado = usuarioDAO.iniciarSesion(user, pass);

            if (usuarioLogueado != null) {
                loggedIn = true;
                JOptionPane.showMessageDialog(null, "Bienvenido, " + usuarioLogueado.getNombreUsuario() +
                                " (" + usuarioLogueado.getRol() + ")",
                        "LOGIN EXITOSO", JOptionPane.INFORMATION_MESSAGE);

                mostrarMenuPrincipal(usuarioLogueado); // Pasar al menú principal
            } else {
                JOptionPane.showMessageDialog(null, "Credenciales incorrectas. Intente de nuevo.",
                        "ERROR DE LOGIN", JOptionPane.ERROR_MESSAGE);
            }
        } catch (Exception e) {
            // Manejo de excepción de la DB (Parte 3 y 4)
            JOptionPane.showMessageDialog(null, "Error al conectar o verificar credenciales. Revise app.log.",
                    "ERROR DEL SISTEMA", JOptionPane.ERROR_MESSAGE);
            // Aquí debes llamar a tu logger para registrar 'e' en app.log (Parte 4)
        }
    }
}

/**
 * Muestra el menú principal con opciones según el rol.
 */
/* private static void mostrarMenuPrincipal(Usuario usuario) {
    String rol = usuario.getRol();
    String opcionesMenu = "";

    // Opciones comunes para todos
    opcionesMenu += "1. Gestión de Productos\n";
    opcionesMenu += "2. Registrar Venta\n";
    opcionesMenu += "3. Gestión de Proveedores\n";

    // Opciones solo para ADMIN
    if ("ADMIN".equals(rol)) {
        opcionesMenu += "4. Gestión de Usuarios\n";
        opcionesMenu += "5. Exportar Reportes (CSV)\n";
    }

    opcionesMenu += "0. Cerrar Sesión";

    String input = "";
    do {
        input = JOptionPane.showInputDialog(null,
                "Seleccione una opción:\n" + opcionesMenu,
                "MENÚ PRINCIPAL (" + rol + ")",
                JOptionPane.PLAIN_MESSAGE);

        if (input == null || "0".equals(input)) {
            JOptionPane.showMessageDialog(null, "Cerrando sesión...", "Adiós", JOptionPane.INFORMATION_MESSAGE);
            // Aquí podrías cerrar la aplicación o volver al login si lo deseas.
            System.exit(0);
        }

        ejecutarOpcion(input, rol);

    } while (input != null && !"0".equals(input));
}

/**
 * Llama a los métodos específicos de cada funcionalidad (simulado).
 */
 /* private static void ejecutarOpcion(String opcion, String rol) {
    switch (opcion) {
        case "1":
            JOptionPane.showMessageDialog(null, "Funcionalidad: Gestión de Productos");
            // Lógica para mostrar CRUD de productos
            break;
        case "2":
            JOptionPane.showMessageDialog(null, "Funcionalidad: Registrar Venta (¡Aquí se usa la Transacción!)");
            // Lógica para registrar venta (donde se llama a TransactionDAOImpl.registrarventa)
            break;
        // ... otras opciones
        case "5":
            if ("ADMIN".equals(rol)) {
                JOptionPane.showMessageDialog(null, "Funcionalidad: Exportar Reportes CSV");
                // Lógica para la Parte 4
                break;
            }
        default:
            JOptionPane.showMessageDialog(null, "Opción no válida o sin permiso.", "Error", JOptionPane.ERROR_MESSAGE);
    }
}
}*/

