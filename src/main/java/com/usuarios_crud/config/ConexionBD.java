/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.usuarios_crud.config;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * Clase utilitaria para gestionar la conexión a la base de datos MySQL.
 * Proporciona métodos estáticos para establecer conexiones con la base de datos.
 * 
 * @author Javier
 */
public final class ConexionBD {
    
    /**
     * URL de conexión a la base de datos MySQL
     */
    private static final String URL = "jdbc:mysql://localhost:3306/usuariosdb?serverTimezone=UTC";
    
    /**
     * Usuario para la conexión a MySQL
     */
    private static final String USER = "root";
    
    /**
     * Contraseña para la conexión a MySQL
     */
    private static final String PASSWORD = "";
    
    /**
     * Constructor privado para evitar la instanciación de la clase.
     * Esta clase solo contiene métodos estáticos.
     */
    private ConexionBD() {
        // Clase utilitaria, no debe ser instanciada
    }
    
    /**
     * Establece y retorna una conexión a la base de datos MySQL.
     * Si la conexión falla, se imprime un mensaje de error y se retorna null.
     * 
     * @return Connection objeto de conexión a la base de datos, o null si falla la conexión
     */
    public static Connection getConnection() {
        Connection conn = null;
        try {
            conn = DriverManager.getConnection(URL, USER, PASSWORD);
            System.out.println("Conexion establecida a MySQL");
        } catch (SQLException e) {
            System.err.println("Error de conexion: " + e.getMessage());
            e.printStackTrace();
        }
        return conn;
    }
}
