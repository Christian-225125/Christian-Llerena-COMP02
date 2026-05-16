package com.llerena;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        Biblioteca mBiblioteca= new Biblioteca();

        Libro libro1 =new Libro("L001", "Cien años de soledad");
        libro1.agregarDetalle("Autor", "Gabriel Garcia Marquez");
        libro1.agregarDetalle("Paginas", "471"); 
        Libro libro2 =new Libro("L002", "Don Quijote de la Mancha");
        libro2.agregarDetalle("Autor", "Miguel de Cervantes");
        libro2.agregarDetalle("Paginas", "863");
        
        Revista revista1= new Revista("R001", "National Geographic");
        revista1.agregarDetalle("Mes", "Mayo");
        revista1.agregarDetalle("Edicion", "245");

        mBiblioteca.registrarRecurso(libro1);
        mBiblioteca.registrarRecurso(libro2);
        mBiblioteca.registrarRecurso(revista1);

        mBiblioteca.mostrarInventario();

        System.out.println("\nBuscando Recurso L001....");
        Recurso encontrado=mBiblioteca.buscarPorId("L001");
        if(encontrado!=null){
            System.out.println("Resultado de busqueda: "+encontrado.getTitulo());
        }
        System.out.println("\nBuscando Recurso R001....");
        Recurso encontrado2=mBiblioteca.buscarPorId("R001");
        if(encontrado!=null){
            System.out.println("Resultado de busqueda: "+encontrado2.getTitulo());
        }
        System.out.println("\n-LIBROS-");

        List<Recurso> libros = mBiblioteca.filtrar(new Libro("", ""));

        for (Recurso r : libros) {
            System.out.println(r.getTitulo());
        
        }
        System.out.println("\n-REVISTAS-");
        List<Recurso> revistas = mBiblioteca.filtrar(new Revista("", ""));
        for (Recurso r : revistas) {
            System.out.println(r.getTitulo());
        }
    }
}