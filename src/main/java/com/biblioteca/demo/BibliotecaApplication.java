package com.biblioteca.demo;

import java.util.LinkedList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import com.biblioteca.demo.Repositorios.IAutorRepositorio;
import com.biblioteca.demo.Repositorios.ILibroRepositorio;
import com.biblioteca.demo.modelos.Autor;
import com.biblioteca.demo.modelos.Libro;

@SpringBootApplication
public class BibliotecaApplication implements CommandLineRunner{

	public static void main(String[] args) {
		SpringApplication.run(BibliotecaApplication.class, args);
	}

	@Override
	public void run(String... args) throws Exception {
		//guardarAutores();
		//guardarLibros();
	}
	@Autowired
	private IAutorRepositorio repoAutor;
	@Autowired
	private ILibroRepositorio repoLibro;
	
	private List<Autor> getAutores(){
		List<Autor> lista = new LinkedList<Autor>();
		Autor Autor1 = new Autor();
		Autor1.setNombre("George Orwell");
		repoAutor.save(Autor1);
		lista.add(Autor1);
		Autor Autor2 = new Autor();
		Autor2.setNombre("Genevieve Cogman");
		repoAutor.save(Autor2);
		lista.add(Autor2);
		Autor Autor3 = new Autor();
		Autor3.setNombre("Mary Shelly");
		repoAutor.save(Autor3);
		lista.add(Autor3);
		Autor Autor4 = new Autor();
		Autor4.setNombre("Fidel Torres");
		repoAutor.save(Autor4);
		lista.add(Autor4);
		return lista;
	}
	private void guardarAutores() {
		List<Autor> lista = getAutores();
		repoAutor.saveAll(lista);
	}
	private List<Libro> getLibros(){
		List<Libro> lista = new LinkedList<Libro>();
		//Libro1
		Libro Libro1 = new Libro();
		Libro1.setTitulo("1984");
		Libro1.setImagen("1984.jpg");
		Autor autor1 = new Autor();
		autor1.setId(1);
		Libro1.setAutor(autor1);
		repoLibro.save(Libro1);
		//Libro2
		Libro Libro2 = new Libro();
		Libro2.setTitulo("La Biblioteca Invisible");
		Libro2.setImagen("La Biblioteca Invisible.jpg");
		Autor autor2 = new Autor();
		autor2.setId(2);
		Libro2.setAutor(autor2);
		repoLibro.save(Libro2);
		//Libro3
		Libro Libro3 = new Libro();
		Libro3.setTitulo("Frankenstein");
		Libro3.setImagen("Frankenstein.jpg");
		Autor autor3 = new Autor();
		autor3.setId(3);
		Libro3.setAutor(autor3);
		repoLibro.save(Libro3);
		//Libro4
		Libro Libro4 = new Libro();
		Libro4.setTitulo("Los Militares en el poder");
		Libro4.setImagen("Los Militares en el poder.jpg");
		Autor autor4 = new Autor();
		autor4.setId(4);
		Libro4.setAutor(autor4);
		repoLibro.save(Libro4);
		//add
		lista.add(Libro1);
		lista.add(Libro2);
		lista.add(Libro3);
		lista.add(Libro4);
		return lista;
	}
	private void guardarLibros() {
		List<Libro> lista = getLibros();
		repoLibro.saveAll(lista);
	}
}
