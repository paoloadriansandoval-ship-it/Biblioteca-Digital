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
import com.biblioteca.demo.modelos.Autor;

@Controller
@RequestMapping("/Autor")
public class ControladorAutor {

    @Autowired
    private IServciosAutor autorServicio;

    @GetMapping
    public String listarAutores(Model model) {
        model.addAttribute("Autores", autorServicio.listarAutores());
        return "Autores";
    }
    
    @GetMapping("/nuevo")
    public String nuevoAutor(Model model) {
        model.addAttribute("Autor", new Autor());
        return "nuevoAutor";
    }

    @PostMapping("/guardar")
    public String guardarLibro(@ModelAttribute Autor autor) {
        autorServicio.CreateAutor(autor);
        return "redirect:/Autor";
    }
    @GetMapping("/editar/{id}")
    public String editarAutor(@PathVariable Integer id, Model model) {
        Autor autor = autorServicio.ReadAutor(id);
        model.addAttribute("autor", autor);
        model.addAttribute("autores", autorServicio.listarAutores());
        return "editarAutor";
    }
    @PostMapping("/actualizar")
    public String actualizarAutor(@ModelAttribute Autor autor) {
        autorServicio.UpdateAutor(autor);
        return "redirect:/Autor";
    }
    @GetMapping("/eliminar/{id}")
    public String eliminarAutor(@PathVariable Integer id) {
        autorServicio.DeleteAutor(id);
        return "redirect:/Autor";
    }
}
