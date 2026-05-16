package com.llerena;
import java.util.ArrayList;
import java.util.List;
public class Biblioteca {
private final List<Recurso> inventario;

    public Biblioteca() {
        this.inventario = new ArrayList<>();
    }
    public void registrarRecurso(Recurso r) {
        this.inventario.add(r);
    }
    public List<Recurso> filtrar( Recurso tipo) {
        List<Recurso> filtrados = new ArrayList<>();
        for (Recurso r : inventario) {
            if (r.getClass()==tipo.getClass()) {
                filtrados.add(r);
            }
        }
        return filtrados;
    }
    public Recurso buscarPorId(String id){
        for (Recurso r : inventario) {
            if (r.getId().equals(id)) {
                return r;
            }
        }
        return null;
    }
    public void  mostrarInventario(){
        for (Recurso r : inventario) {
            r.mostrarFichaTecnica();
        }
    }
    
}
