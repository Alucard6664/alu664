package com.mycompany.proyectojdsa;

import com.mycompany.proyectojdsa.controlador.controlador_iniciar_sesion;
import com.mycompany.proyectojdsa.vista.ventana_iniciar_sesion;

public class ProyectoJDSA {
    public static void main(String[] args) {
        // Iniciamos con el Login
        ventana_iniciar_sesion login = new ventana_iniciar_sesion();
        
        // El controlador de login solo necesita la vista por ahora
        controlador_iniciar_sesion control = new controlador_iniciar_sesion(login);
        
        login.setVisible(true);
    }
}