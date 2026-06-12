package com.example.avance_proyecto.modelo;

public class Cliente {
    private String dni;
    private String nombreCliente;
    private String telefono;
        
    public Cliente() {
    }

    public Cliente(String dni, String nombreCliente, String telefono) {
        this.dni = dni;
        this.nombreCliente = nombreCliente;
        this.telefono = telefono;
    }

    public String getDni() {
        return dni;
    }
    public void setDni(String dni) {
        this.dni = dni;
    }
    public String getNombreCliente() {
        return nombreCliente;
    }
    public void setNombreCliente(String nombreCliente) {
        this.nombreCliente = nombreCliente;
    }
    public String getTelefono() {
        return telefono;
    }
    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }
        
}
