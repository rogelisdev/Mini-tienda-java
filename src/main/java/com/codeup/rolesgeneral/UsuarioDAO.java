package com.codeup.rolesgeneral;


    // Esta clase SIMULA la conexión a la base de datos
    public class UsuarioDAO {

        // Método simulado que buscaría en la DB
        public Usuario iniciarSesion(String user, String pass) {
            // En un proyecto real, consultarías la DB aquí.

            if ("admin".equals(user) && "123".equals(pass)) {
                // Usuario con permisos máximos
                return new Usuario(user, Rol.ADMIN);
            } else if ("vendedor".equals(user) && "456".equals(pass)) {
                // Usuario con permisos limitados
                return new Usuario(user, Rol.EMPLEADO);
            } else if ("invitado".equals(user) && "789".equals(pass)) {
                // Usuario con permisos de solo lectura
                return new Usuario(user, Rol.INVITADO);
            }

            return null; // Credenciales incorrectas
        }
    }
