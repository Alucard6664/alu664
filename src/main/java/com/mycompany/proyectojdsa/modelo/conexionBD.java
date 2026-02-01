package com.mycompany.proyectojdsa.modelo;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class conexionBD {
    // Usamos tus constantes con los parámetros de SSL y Zona Horaria
    private static final String URL = "jdbc:mysql://localhost:3306/JDSAmoda?useSSL=false&serverTimezone=UTC";
    private static final String USUARIO = "root";
    private static final String CLAVE = "123045"; // Tu contraseña personalizada

    /**
     * Método para conectar a la base de datos.
     * Al usar Maven y versiones modernas de MySQL, ya no es 100% necesario el Class.forName
     */
    public static Connection obtener_conexion() {
        try {
            Connection con = DriverManager.getConnection(URL, USUARIO, CLAVE);
            System.out.println("Conexion exitosa a JDSAmoda");
            return con;
        } catch (SQLException e) {
            System.out.println("Error de conexion");
            System.out.println(e.getMessage());
            return null;
        }
    }
}