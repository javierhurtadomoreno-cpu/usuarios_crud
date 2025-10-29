/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import com.usuarios_crud.config.ConexionBD;
import model.Usuario;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

/**
 * Clase de Acceso a Datos (DAO) para la entidad Usuario.
 * Gestiona todas las operaciones de base de datos relacionadas con usuarios:
 * inserción, consulta, actualización y eliminación.
 * 
 * @author Javier
 */
public class UsuarioDAO {
    
    /**
     * Consulta SQL para insertar un nuevo usuario
     */
    private static final String SQL_INSERT = "INSERT INTO usuarios (nombre, correo, contrasena) VALUES (?, ?, ?)";
    
    /**
     * Consulta SQL para obtener todos los usuarios
     */
    private static final String SQL_SELECT_ALL = "SELECT * FROM usuarios";
    
    /**
     * Consulta SQL para actualizar un usuario
     */
    private static final String SQL_UPDATE = "UPDATE usuarios SET nombre = ?, correo = ?, contrasena = ? WHERE idUsuario = ?";
    
    /**
     * Consulta SQL para eliminar un usuario
     */
    private static final String SQL_DELETE = "DELETE FROM usuarios WHERE idUsuario = ?";
    
    /**
     * Inserta un nuevo usuario en la base de datos.
     * Incluye nombre, correo electrónico y contraseña.
     * 
     * @param usuario Objeto Usuario con los datos a insertar, no debe ser null
     */
    public void insertarUsuario(Usuario usuario) {
        if (usuario == null) {
            throw new IllegalArgumentException("El usuario no puede ser null");
        }
        
        try (Connection conn = ConexionBD.getConnection();
             PreparedStatement stmt = conn.prepareStatement(SQL_INSERT)) {

            stmt.setString(1, usuario.getNombre());
            stmt.setString(2, usuario.getCorreo());
            stmt.setString(3, usuario.getContrasena());
            stmt.executeUpdate();

        } catch (SQLException e) {
            System.err.println("Error al insertar usuario: " + e.getMessage());
            e.printStackTrace();
        }
    }

    /**
     * Consulta y retorna todos los usuarios registrados en la base de datos.
     * 
     * @return Lista de objetos Usuario con todos los usuarios encontrados, nunca null
     */
    public List<Usuario> consultarUsuarios() {
        List<Usuario> usuarios = new ArrayList<>();
        try (Connection conn = ConexionBD.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(SQL_SELECT_ALL)) {

            while (rs.next()) {
                try {
                    // Manejar valores null de la base de datos usando valores por defecto
                    int id = rs.getInt("idUsuario");
                    String nombre = rs.getString("nombre");
                    String correo = rs.getString("correo");
                    String contrasena = rs.getString("contrasena");
                    
                    // Proporcionar valores por defecto si hay nulls en la BD
                    nombre = (nombre == null) ? "" : nombre;
                    correo = (correo == null) ? "" : correo;
                    contrasena = (contrasena == null) ? "" : contrasena;
                    
                    usuarios.add(new Usuario(id, nombre, correo, contrasena));
                } catch (IllegalArgumentException e) {
                    System.err.println("Error al procesar usuario de la BD: " + e.getMessage());
                    // Continuar con el siguiente usuario en lugar de fallar completamente
                }
            }

        } catch (SQLException e) {
            System.err.println("Error al consultar usuarios: " + e.getMessage());
            e.printStackTrace();
        }
        return usuarios;
    }

    /**
     * Actualiza los datos de un usuario existente en la base de datos.
     * Permite modificar el nombre, correo electrónico y contraseña.
     * 
     * @param idUsuario Identificador del usuario a actualizar
     * @param nuevoNombre Nuevo nombre del usuario, no debe ser null ni vacío
     * @param nuevoCorreo Nuevo correo electrónico del usuario, no debe ser null ni vacío
     * @param nuevaContrasena Nueva contraseña del usuario, no debe ser null ni vacío
     * @return true si la actualización fue exitosa, false en caso contrario
     */
    public boolean actualizarUsuario(int idUsuario, String nuevoNombre, String nuevoCorreo, String nuevaContrasena) {
        if (idUsuario <= 0) {
            throw new IllegalArgumentException("El ID del usuario debe ser mayor que cero");
        }
        if (nuevoNombre == null || nuevoNombre.trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre no puede ser null o vacío");
        }
        if (nuevoCorreo == null || nuevoCorreo.trim().isEmpty()) {
            throw new IllegalArgumentException("El correo no puede ser null o vacío");
        }
        if (nuevaContrasena == null || nuevaContrasena.trim().isEmpty()) {
            throw new IllegalArgumentException("La contraseña no puede ser null o vacía");
        }
        
        try (Connection conn = ConexionBD.getConnection();
             PreparedStatement stmt = conn.prepareStatement(SQL_UPDATE)) {

            stmt.setString(1, nuevoNombre);
            stmt.setString(2, nuevoCorreo);
            stmt.setString(3, nuevaContrasena);
            stmt.setInt(4, idUsuario);
            return stmt.executeUpdate() > 0;

        } catch (SQLException e) {
            System.err.println("Error al actualizar usuario: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }

    /**
     * Elimina un usuario de la base de datos basado en su identificador.
     * 
     * @param idUsuario Identificador del usuario a eliminar, debe ser mayor que cero
     * @return true si la eliminación fue exitosa, false en caso contrario
     */
    public boolean eliminarUsuario(int idUsuario) {
        if (idUsuario <= 0) {
            throw new IllegalArgumentException("El ID del usuario debe ser mayor que cero");
        }
        
        try (Connection conn = ConexionBD.getConnection();
             PreparedStatement stmt = conn.prepareStatement(SQL_DELETE)) {

            stmt.setInt(1, idUsuario);
            return stmt.executeUpdate() > 0;

        } catch (SQLException e) {
            System.err.println("Error al eliminar usuario: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }
}

