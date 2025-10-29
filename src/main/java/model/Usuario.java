/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 * Clase modelo que representa un usuario del sistema.
 * Contiene los datos básicos de un usuario: identificador, nombre, correo y contraseña.
 * 
 * @author Javier
 */
public class Usuario {
    
    /**
     * Identificador único del usuario en la base de datos
     */
    private int idUsuario;
    
    /**
     * Nombre completo del usuario
     */
    private String nombre;
    
    /**
     * Correo electrónico del usuario
     */
    private String correo;
    
    /**
     * Contraseña del usuario
     */
    private String contrasena;

    /**
     * Constructor que inicializa todos los atributos del usuario
     * 
     * @param idUsuario Identificador único del usuario
     * @param nombre Nombre completo del usuario, no debe ser null
     * @param correo Correo electrónico del usuario, no debe ser null
     * @param contrasena Contraseña del usuario, no debe ser null
     */
    public Usuario(int idUsuario, String nombre, String correo, String contrasena) {
        if (nombre == null) {
            throw new IllegalArgumentException("El nombre no puede ser null");
        }
        if (correo == null) {
            throw new IllegalArgumentException("El correo no puede ser null");
        }
        if (contrasena == null) {
            throw new IllegalArgumentException("La contraseña no puede ser null");
        }
        this.idUsuario = idUsuario;
        this.nombre = nombre;
        this.correo = correo;
        this.contrasena = contrasena;
    }

    /**
     * Obtiene el identificador del usuario
     * 
     * @return El identificador único del usuario
     */
    public int getIdUsuario() { 
        return idUsuario; 
    }
    
    /**
     * Establece el identificador del usuario
     * 
     * @param idUsuario El nuevo identificador del usuario
     */
    public void setIdUsuario(int idUsuario) { 
        this.idUsuario = idUsuario; 
    }

    /**
     * Obtiene el nombre del usuario
     * 
     * @return El nombre completo del usuario
     */
    public String getNombre() { 
        return nombre; 
    }
    
    /**
     * Establece el nombre del usuario
     * 
     * @param nombre El nuevo nombre del usuario
     */
    public void setNombre(String nombre) { 
        this.nombre = nombre; 
    }

    /**
     * Obtiene el correo electrónico del usuario
     * 
     * @return El correo electrónico del usuario
     */
    public String getCorreo() { 
        return correo; 
    }
    
    /**
     * Establece el correo electrónico del usuario
     * 
     * @param correo El nuevo correo electrónico del usuario
     */
    public void setCorreo(String correo) { 
        this.correo = correo; 
    }

    /**
     * Obtiene la contraseña del usuario
     * 
     * @return La contraseña del usuario
     */
    public String getContrasena() { 
        return contrasena; 
    }
    
    /**
     * Establece la contraseña del usuario
     * 
     * @param contrasena La nueva contraseña del usuario
     */
    public void setContrasena(String contrasena) { 
        this.contrasena = contrasena; 
    }  
}

