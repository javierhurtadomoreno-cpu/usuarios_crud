/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.usuarios_crud;
import view.UsuarioFormulario;
import javax.swing.SwingUtilities;

/**
 * Clase principal de la aplicación CRUD de usuarios.
 * Punto de entrada del programa que lanza la interfaz gráfica de usuario.
 * 
 * @author Javier
 */
public class Main {

    /**
     * Método principal que inicia la aplicación.
     * Configura y muestra la interfaz gráfica para la gestión de usuarios.
     * 
     * @param args Argumentos de la línea de comandos (no utilizados)
     */
    public static void main(String[] args) {
        System.out.println("Hello Javier Welcome !");
        
        // Lanzar la interfaz gráfica en el hilo de eventos de Swing
        SwingUtilities.invokeLater(() -> {
            new UsuarioFormulario().setVisible(true);
        });
        
        /* Código de ejemplo para operaciones desde consola (comentado)
        UsuarioService usuarioService = new UsuarioService();
        
        // Insertar usuarios
        usuarioService.agregarUsuario(new Usuario(0, "Laura Martínez", "laura.martinez@mail.com", "lmz123"));
        usuarioService.agregarUsuario(new Usuario(0, "Pedro Sánchez", "pedro.sanchez@mail.com", "ps4567"));
        
        // Consultar
        System.out.println("Usuarios registrados:");
        usuarioService.obtenerUsuarios().forEach(u ->
            System.out.println(u.getIdUsuario() + " - " + u.getNombre() + " - " + u.getCorreo())
        );
        
        // Actualizar (ahora requiere contraseña)
        // usuarioService.modificarUsuario(2, "PedroS.", "pedros@mail.com", "nuevaContrasena123");
        */
    }
}
