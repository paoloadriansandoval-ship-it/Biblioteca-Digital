package com.biblioteca.demo.Services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.biblioteca.demo.Repositorios.ILibroRepositorio;
import com.biblioteca.demo.modelos.Libro;

@Service
public class ImplementacionesLibro implements IServiciosLibro{
	
	@Autowired
    private ILibroRepositorio Repolibro;
	
	@Override
	public List<Libro> listarLibros() {
		return (List<Libro>) Repolibro.findAll();
	}

	@Override
	public void CreateLibro(Libro libro) {
		Repolibro.save(libro);
	}

	@Override
	public Libro ReadLibro(Integer id) {
		return Repolibro.findById(id).orElse(null);
	}

	@Override
	public void UpdateLibro(Libro libro) {
		Repolibro.save(libro);
	}

	@Override
	public void DeleteLibro(Integer id) {
		Repolibro.deleteById(id);
	}

}
