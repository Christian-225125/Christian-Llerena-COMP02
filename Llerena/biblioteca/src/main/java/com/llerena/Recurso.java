package com.llerena;

import java.util.HashMap;
import java.util.Map;
public abstract  class Recurso {
    
    private String id;
    private String titulo;
    private boolean disponible;
    private final Map <String, String> detalles;
    
    public Recurso(String id,String titulo) {
        this.id = id;
        this.titulo = titulo;
        this.detalles = new HashMap<>();
    }   
    

    public String getId() {
        return id;
    }
    public void setId(String id) {
        this.id = id;
    }
    public String getTitulo() {
        return titulo;
    }
    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }
    
    public boolean isDisponible() {
        return disponible;
    }
    public void setDisponible(boolean disponible) {
        this.disponible = disponible;
    }
   public void agregarDetalle(String clave, String valor) {
    detalles.put(clave, valor);
}
   public void mostrarFichaTecnica() {
    System.out.println("-------------------------");
    System.out.println(" ID: " + id);
    System.out.println("Titulo: " + titulo);
    System.out.println("Disponible: " + (disponible? "Disponible" : "Prestado"));
    System.out.println("-------------------------");
    detalles.forEach((llave, valor) -> {
        System.out.println(llave + ": " + valor);
    });
    System.out.println("-------------------------");
    }
    
}
