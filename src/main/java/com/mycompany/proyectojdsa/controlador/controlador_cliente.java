package com.mycompany.proyectojdsa.controlador;

import com.mycompany.proyectojdsa.modelo.cliente;
import com.mycompany.proyectojdsa.modelo.cliente_datos;
import com.mycompany.proyectojdsa.vista.ventana_registro;
import com.mycompany.proyectojdsa.vista.ventana_iniciar_sesion;
import javax.swing.JOptionPane;

public class controlador_cliente {

    private cliente modelo;
    private cliente_datos consultas;
    private ventana_registro vista;

    public controlador_cliente(cliente modelo, cliente_datos consultas, ventana_registro vista) {
        this.modelo = modelo;
        this.consultas = consultas;
        this.vista = vista;

        // Escuchamos el botón de registrar
        this.vista.getBtnRegistrar().addActionListener(e -> ejecutar_registro());
        
        // Escuchamos el botón de regresar
        this.vista.getBtnRegresar().addActionListener(e -> regresar_al_inicio());
    }

    public void ejecutar_registro() {
        // 1. Extraemos los datos quitando espacios accidentales
        String cedula = vista.getCajaCedula().getText().trim();
        String nombre = vista.getCajaNombre().getText().trim();
        String apellido = vista.getCajaApellido().getText().trim();
        String email = vista.getCajaEmail().getText().trim();
        String telefono = vista.getCajaTelefono().getText().trim();
        String provincia = vista.getCajaProvincia().getText().trim();
        String direccion = vista.getCajaDireccion().getText().trim();
        String clave = new String(vista.getCajaPassword().getPassword());

        // 2. VALIDACIÓN: Campos vacíos
        if (cedula.isEmpty() || nombre.isEmpty() || apellido.isEmpty() || email.isEmpty() || 
            telefono.isEmpty() || provincia.isEmpty() || direccion.isEmpty() || clave.isEmpty()) {
            
            JOptionPane.showMessageDialog(vista, "⚠ todos los campos son obligatorios.");
        } 
        // 3. VALIDACIÓN: Solo letras en nombre y apellido
        else if (!nombre.matches("[a-zA-ZáéíóúÁÉÍÓÚñÑ ]+") || !apellido.matches("[a-zA-ZáéíóúÁÉÍÓÚñÑ ]+")) {
            JOptionPane.showMessageDialog(vista, "⚠ el nombre y el apellido solo pueden tener letras.");
        }
        // 4. VALIDACIÓN: Solo números en cédula (10 dígitos) y teléfono
        else if (!cedula.matches("\\d{10}") || !telefono.matches("\\d+")) {
            JOptionPane.showMessageDialog(vista, "⚠ la cédula debe tener 10 números y el teléfono solo números.");
        }
        // 5. VALIDACIÓN: Formato de correo
        else if (!email.contains("@") || !email.contains(".")) {
            JOptionPane.showMessageDialog(vista, "⚠ el formato del correo no es válido.");
        } 
        // 6. GUARDAR SI TODO ESTÁ BIEN
        else {
            modelo.setCedula(cedula);
            modelo.setNombre(nombre);
            modelo.setApellido(apellido);
            modelo.setEmail(email);
            modelo.setTelefono(telefono);
            modelo.setProvincia(provincia);
            modelo.setDireccion(direccion);
            modelo.setPassword(clave);
            modelo.setRol("cliente");

            if (consultas.registrar_cliente(modelo)) {
                JOptionPane.showMessageDialog(vista, "¡registro exitoso! ya puedes iniciar sesión.");
                limpiar_cajas(); // <--- Aquí ya no debería darte error
            } else {
                JOptionPane.showMessageDialog(vista, "error al registrar. la cédula o el correo podrían ya existir.");
            }
        }
    }

    // Método para regresar al login
    private void regresar_al_inicio() {
        ventana_iniciar_sesion inicio = new ventana_iniciar_sesion();
        controlador_iniciar_sesion con = new controlador_iniciar_sesion(inicio);
        inicio.setVisible(true);
        vista.dispose(); 
    }

    // MÉTODO QUE LIMPIA LAS CAJAS DESPUÉS DE REGISTRAR
    private void limpiar_cajas() {
        vista.getCajaCedula().setText("");
        vista.getCajaNombre().setText("");
        vista.getCajaApellido().setText("");
        vista.getCajaEmail().setText("");
        vista.getCajaTelefono().setText("");
        vista.getCajaProvincia().setText("");
        vista.getCajaDireccion().setText("");
        vista.getCajaPassword().setText("");
    }
}