
package com.mycompany.proyectojdsa.modelo;

public class cliente {
    // Atributos Privados (Encapsulamiento)
    private int clienteID;
    private String nombre;
    private String apellido;
    private String email;
    private String password;
    private String cedula;
    private String telefono;
    private String provincia;
    private String direccion;
    private String rol;

    // 1. Constructor Vacío (Importante para flexibilidad del modelo)
    public cliente() {
    }

    // 2. Constructor con Parámetros (Para inicializar el objeto con datos)
    public cliente(int clienteID, String nombre, String apellido, String email, String password, 
                   String cedula, String telefono, String provincia, String direccion, String rol) {
        this.clienteID = clienteID;
        this.nombre = nombre;
        this.apellido = apellido;
        this.email = email;
        this.password = password;
        this.cedula = cedula;
        this.telefono = telefono;
        this.provincia = provincia;
        this.direccion = direccion;
        this.rol = rol;
    }

    // 3. Métodos Getter y Setter (Acceso controlado a los datos)
    
    public int getClienteID() { return clienteID; }
    public void setClienteID(int clienteID) { this.clienteID = clienteID; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getApellido() { return apellido; }
    public void setApellido(String apellido) { this.apellido = apellido; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }

    public String getCedula() { return cedula; }
    public void setCedula(String cedula) { this.cedula = cedula; }

    public String getTelefono() { return telefono; }
    public void setTelefono(String telefono) { this.telefono = telefono; }

    public String getProvincia() { return provincia; }
    public void setProvincia(String provincia) { this.provincia = provincia; }

    public String getDireccion() { return direccion; }
    public void setDireccion(String direccion) { this.direccion = direccion; }

    public String getRol() { return rol; }
    public void setRol(String rol) { this.rol = rol; }
}