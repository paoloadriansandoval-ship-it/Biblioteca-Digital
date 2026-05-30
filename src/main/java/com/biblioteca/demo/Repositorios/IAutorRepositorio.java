package com.biblioteca.demo.Repositorios;

import org.springframework.data.repository.CrudRepository;

import com.biblioteca.demo.modelos.Autor;

public interface IAutorRepositorio extends CrudRepository<Autor, Integer>{

}
