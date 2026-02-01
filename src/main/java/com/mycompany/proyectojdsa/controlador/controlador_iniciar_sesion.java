package com.mycompany.proyectojdsa.controlador;

import com.mycompany.proyectojdsa.modelo.cliente;
import com.mycompany.proyectojdsa.modelo.cliente_datos;
import com.mycompany.proyectojdsa.vista.ventana_iniciar_sesion;
import com.mycompany.proyectojdsa.vista.menu_principal;
import com.mycompany.proyectojdsa.vista.menu_administrador;
import com.mycompany.proyectojdsa.vista.ventana_registro;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JOptionPane;

public class controlador_iniciar_sesion implements ActionListener {

    private ventana_iniciar_sesion vista;

    public controlador_iniciar_sesion(ventana_iniciar_sesion vista) {
        this.vista = vista;
        this.vista.getBtnIngresar().addActionListener(this);
        this.vista.getBtnRegistrarse().addActionListener(this);
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        if (e.getSource() == vista.getBtnIngresar()) {
            String correo = vista.getCajaCorreo().getText().trim();
            String clave = new String(vista.getCajaPasword().getPassword());

            if (correo.isEmpty() || clave.isEmpty()) {
                JOptionPane.showMessageDialog(vista, "⚠ Por favor, rellene todos los campos.");
            } else {
                cliente modelo_login = new cliente();
                cliente_datos consultas = new cliente_datos();

                modelo_login.setEmail(correo);
                modelo_login.setPassword(clave);

                // Validamos credenciales
                if (consultas.iniciar_sesion(modelo_login)) {
                    // SI ENTRA, preguntamos su rol
                    String rol = consultas.obtener_rol(correo);

                    if (rol.equalsIgnoreCase("admin")) {
                        JOptionPane.showMessageDialog(vista, "Bienvenido, Administrador");
                        menu_administrador admin = new menu_administrador();
                        admin.setVisible(true);
                    } else {
                        JOptionPane.showMessageDialog(vista, "Bienvenido a JDSAmoda");
                        menu_principal cliente_vista = new menu_principal();
                        cliente_vista.setVisible(true);
                    }
                    vista.dispose(); // Cerramos el Login
                } else {
                    JOptionPane.showMessageDialog(vista, "Correo o contraseña incorrectos.");
                }
            }
        }

        if (e.getSource() == vista.getBtnRegistrarse()) {
            ventana_registro vr = new ventana_registro();
            cliente c = new cliente();
            cliente_datos cd = new cliente_datos();
            new controlador_cliente(c, cd, vr);
            vr.setVisible(true);
            vista.dispose();
        }
    }
}