package com.mycompany.proyectojdsa.modelo;
/*Tomará un objeto de la clase cliente y lo guardará en la tabla Clientes de MySQL.
Usará la clase conexionBD para pedir la "llave" y ejecutar el comando SQL.
*/

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class cliente_datos {

public boolean registrar_cliente(cliente c) {
    // SQL actualizado con Provincia y Rol
    String sql = "INSERT INTO Clientes (Nombre, Apellido, Email, Password, Cedula, Telefono, Provincia, Direccion, Rol) VALUES (?,?,?,?,?,?,?,?,?)";
    
    try (Connection cn = conexionBD.obtener_conexion(); 
         PreparedStatement ps = cn.prepareStatement(sql)) {
        
        ps.setString(1, c.getNombre());
        ps.setString(2, c.getApellido());
        ps.setString(3, c.getEmail());
        ps.setString(4, c.getPassword());
        ps.setString(5, c.getCedula());
        ps.setString(6, c.getTelefono());
        ps.setString(7, c.getProvincia()); // NUEVO
        ps.setString(8, c.getDireccion());
        ps.setString(9, c.getRol());       // NUEVO
        
        ps.executeUpdate();
        return true;
    } catch (SQLException e) {
        System.out.println("Error al registrar: " + e.getMessage());
        return false;
    }
}
// Método para validar las credenciales al iniciar sesión
    public boolean iniciar_sesion(cliente c) {
        // Buscamos un registro que coincida con el email y la contraseña
        String sql = "SELECT * FROM Clientes WHERE Email = ? AND Password = ?";
        
        try (Connection cn = conexionBD.obtener_conexion();
             PreparedStatement ps = cn.prepareStatement(sql)) {
            
            ps.setString(1, c.getEmail());
            ps.setString(2, c.getPassword());
            
            // Si el resultado de la consulta tiene datos, significa que el usuario existe
            return ps.executeQuery().next(); 
            
        } catch (SQLException e) {
            System.out.println("error al validar usuario: " + e.getMessage());
            return false;
        }
    }
public String obtener_rol(String correo) {
    String rol = "";
    String sql = "SELECT Rol FROM Clientes WHERE Email = ?";
    
    try (Connection cn = conexionBD.obtener_conexion();
         PreparedStatement ps = cn.prepareStatement(sql)) {
        
        ps.setString(1, correo);
        ResultSet rs = ps.executeQuery();
        
        if (rs.next()) {
            rol = rs.getString("Rol");
        }
    } catch (SQLException e) {
        System.out.println("Error al obtener rol: " + e.getMessage());
    }
    return rol;
}
}