package com.biblioteca.demo.Services;

import java.util.List;

import com.biblioteca.demo.modelos.Autor;

public interface IServciosAutor {
	List<Autor> listarAutores();

    void CreateAutor(Autor autor);

    Autor ReadAutor(Integer id);
    
    void UpdateAutor(Autor autor);
    
    void DeleteAutor(Integer id);
}
