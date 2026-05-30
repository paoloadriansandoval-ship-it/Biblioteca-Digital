package com.biblioteca.demo.Controladores;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.biblioteca.demo.Services.IServciosAutor;
import com.biblioteca.demo.Services.IServiciosLibro;
import com.biblioteca.demo.modelos.Libro;

@Controller
@RequestMapping("/libros")
public class ControladorLibro {
	@Autowired
    private IServiciosLibro libroServicio;

    @Autowired
    private IServciosAutor autorServicio;

    @GetMapping
    public String listarLibros(Model model) {
        model.addAttribute("libros", libroServicio.listarLibros());
        return "libros";
    }
    
    @GetMapping("/nuevo")
    public String nuevoLibro(Model model) {
        model.addAttribute("libro", new Libro());
        model.addAttribute("autores", autorServicio.listarAutores());
        return "nuevoLibro";
    }

    @PostMapping("/guardar")
    public String guardarLibro(@ModelAttribute Libro libro) {
        libroServicio.CreateLibro(libro);
        return "redirect:/libros";
    }

    @GetMapping("/{id}")
    public String detalleLibro(@PathVariable Integer id, Model model) {
        model.addAttribute("libro", libroServicio.ReadLibro(id));
        return "detalleLibro";
    }
    @GetMapping("/editar/{id}")
    public String editarLibro(@PathVariable Integer id, Model model) {
        Libro libro = libroServicio.ReadLibro(id);
        model.addAttribute("libro", libro);
        model.addAttribute("autores", autorServicio.listarAutores());
        return "editarLibro";
    }
    @PostMapping("/actualizar")
    public String actualizarLibro(@ModelAttribute Libro libro) {
        libroServicio.UpdateLibro(libro);
        return "redirect:/libros";
    }
    @GetMapping("/eliminar/{id}")
    public String eliminarLibro(@PathVariable Integer id) {
        libroServicio.DeleteLibro(id);
        return "redirect:/";
    }
}
