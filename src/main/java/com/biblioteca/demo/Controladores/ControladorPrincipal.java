package com.biblioteca.demo.Controladores;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.biblioteca.demo.Services.IServiciosLibro;

@Controller
public class ControladorPrincipal {
	@Autowired
    private IServiciosLibro LibrosServicios;

    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("libros", LibrosServicios.listarLibros());
        return "home";
    }
    
}
