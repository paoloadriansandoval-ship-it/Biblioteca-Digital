package com.biblioteca.demo.Services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.biblioteca.demo.Repositorios.IAutorRepositorio;
import com.biblioteca.demo.modelos.Autor;

@Service
public class ImplementacionesAutor implements IServciosAutor{
	
	@Autowired
    private IAutorRepositorio RepoAutor;

	@Override
	public List<Autor> listarAutores() {
		// TODO Auto-generated method stub
		return (List<Autor>) RepoAutor.findAll();
	}

	@Override
	public void CreateAutor(Autor autor) {
		RepoAutor.save(autor);
	}

	@Override
	public Autor ReadAutor(Integer id) {
		return RepoAutor.findById(id).orElse(null);
	}

	@Override
	public void UpdateAutor(Autor autor) {
		RepoAutor.save(autor);
	}

	@Override
	public void DeleteAutor(Integer id) {
		RepoAutor.deleteById(id);
	}
}
