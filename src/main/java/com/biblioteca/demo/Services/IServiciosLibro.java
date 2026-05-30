package com.biblioteca.demo.Services;

import java.util.List;

import com.biblioteca.demo.modelos.Libro;

public interface IServiciosLibro {
	List<Libro> listarLibros();

    void CreateLibro(Libro libro);

    Libro ReadLibro(Integer id);
    
    void UpdateLibro(Libro libro);
    
    void DeleteLibro(Integer id);
    
}
