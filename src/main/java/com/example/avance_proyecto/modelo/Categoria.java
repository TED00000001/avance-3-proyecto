package com.example.avance_proyecto.modelo;

public class Categoria {
    private String id;
    private String nombreC;
    private String descripcion;
    
    public Categoria() {
    }

    public Categoria(String id, String nombreC, String descripcion) {
        this.id = id;
        this.nombreC = nombreC;
        this.descripcion = descripcion;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getNombreC() {
        return nombreC;
    }

    public void setNombreC(String nombreC) {
        this.nombreC = nombreC;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    
}
