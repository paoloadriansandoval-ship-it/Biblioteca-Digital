package com.biblioteca.demo.Repositorios;

import org.springframework.data.repository.CrudRepository;

import com.biblioteca.demo.modelos.Libro;

public interface ILibroRepositorio extends CrudRepository<Libro, Integer>{

}
