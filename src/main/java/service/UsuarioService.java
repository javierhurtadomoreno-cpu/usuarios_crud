/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package service;
import dao.UsuarioDAO;
import model.Usuario;
import java.util.List;

/**
 * Clase de servicio que proporciona la lógica de negocio para la gestión de usuarios.
 * Actúa como intermediario entre la capa de presentación y la capa de acceso a datos.
 * 
 * @author Javier
 */
public class UsuarioService {
    
    /**
     * Instancia del DAO para realizar operaciones con la base de datos
     */
    private final UsuarioDAO usuarioDAO = new UsuarioDAO();

    /**
     * Agrega un nuevo usuario al sistema.
     * Delega la operación al DAO para insertar el usuario en la base de datos.
     * 
     * @param usuario Objeto Usuario con los datos del nuevo usuario a agregar, no debe ser null
     * @throws IllegalArgumentException si el usuario es null
     */
    public void agregarUsuario(Usuario usuario) {
        if (usuario == null) {
            throw new IllegalArgumentException("El usuario no puede ser null");
        }
        usuarioDAO.insertarUsuario(usuario);
    }

    /**
     * Obtiene la lista de todos los usuarios registrados en el sistema.
     * 
     * @return Lista de objetos Usuario con todos los usuarios encontrados
     */
    public List<Usuario> obtenerUsuarios() {
        return usuarioDAO.consultarUsuarios();
    }

    /**
     * Modifica los datos de un usuario existente.
     * Permite actualizar el nombre, correo electrónico y contraseña.
     * 
     * @param idUsuario Identificador del usuario a modificar
     * @param nombre Nuevo nombre del usuario, no debe ser null ni vacío
     * @param correo Nuevo correo electrónico del usuario, no debe ser null ni vacío
     * @param contrasena Nueva contraseña del usuario, no debe ser null ni vacía
     * @return true si la modificación fue exitosa, false en caso contrario
     * @throws IllegalArgumentException si alguno de los parámetros es inválido
     */
    public boolean modificarUsuario(int idUsuario, String nombre, String correo, String contrasena) {
        if (nombre == null || nombre.trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre no puede ser null o vacío");
        }
        if (correo == null || correo.trim().isEmpty()) {
            throw new IllegalArgumentException("El correo no puede ser null o vacío");
        }
        if (contrasena == null || contrasena.trim().isEmpty()) {
            throw new IllegalArgumentException("La contraseña no puede ser null o vacía");
        }
        return usuarioDAO.actualizarUsuario(idUsuario, nombre, correo, contrasena);
    }

    /**
     * Elimina un usuario del sistema.
     * 
     * @param idUsuario Identificador del usuario a eliminar, debe ser mayor que cero
     * @return true si la eliminación fue exitosa, false en caso contrario
     * @throws IllegalArgumentException si el ID es inválido
     */
    public boolean borrarUsuario(int idUsuario) {
        if (idUsuario <= 0) {
            throw new IllegalArgumentException("El ID del usuario debe ser mayor que cero");
        }
        return usuarioDAO.eliminarUsuario(idUsuario);
    }
}
