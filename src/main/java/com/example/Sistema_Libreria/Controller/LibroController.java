package com.example.Sistema_Libreria.Controller;

import com.example.Sistema_Libreria.Model.Libro;
import com.example.Sistema_Libreria.Service.LibroService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import jakarta.servlet.http.HttpSession; // Importante para la sesión

@Controller
public class LibroController {

    @Autowired
    private LibroService libroService;

    // 1. INVENTARIO (Gestión: Editar, Borrar, Dar de baja)
    @GetMapping("/inventario")
    public String verInventario(Model model, String palabraClave, HttpSession session) {
        if (session.getAttribute("usuarioLogueado") == null) {
            return "redirect:/login";
        }
        
        model.addAttribute("listaLibros", libroService.listarLibros(palabraClave));
        model.addAttribute("palabraClave", palabraClave);
        return "inventario";
    }

    // 2. --- NUEVO: PUNTO DE VENTA (Solo Vender) ---
    @GetMapping("/punto-venta")
    public String verPuntoVenta(Model model, String palabraClave, HttpSession session) {
        if (session.getAttribute("usuarioLogueado") == null) {
            return "redirect:/login";
        }

        // Usamos listarLibrosParaCatalogo para que SOLO salgan los libros ACTIVOS
        // (No tiene sentido intentar vender algo dado de baja)
        model.addAttribute("listaLibros", libroService.listarLibrosParaCatalogo(palabraClave));
        model.addAttribute("palabraClave", palabraClave);
        return "punto_venta"; // Busca punto_venta.html
    }

    // ... (El resto de métodos: nuevo, guardar, editar, eliminar, baja... se quedan IGUAL) ...
    @GetMapping("/nuevo")
    public String mostrarFormularioNuevo(Model model) {
        model.addAttribute("libro", new Libro());
        model.addAttribute("titulo", "Nuevo Libro");
        return "formulario";
    }

    @PostMapping("/guardar")
    public String guardarLibro(@ModelAttribute Libro libro) {
        if (libro.getId() == null) libro.setActivo(true);
        if (libro.getActivo() == null) libro.setActivo(true);
        libroService.guardarLibro(libro);
        return "redirect:/inventario";
    }

    @GetMapping("/editar/{id}")
    public String mostrarFormularioEditar(@PathVariable Long id, Model model) {
        Libro libroExistente = libroService.obtenerPorId(id);
        model.addAttribute("libro", libroExistente);
        model.addAttribute("titulo", "Editar Libro");
        return "formulario";
    }

    @GetMapping("/eliminar/{id}")
    public String eliminarLibro(@PathVariable Long id) {
        libroService.eliminarLibro(id);
        return "redirect:/inventario";
    }

    @GetMapping("/baja/{id}")
    public String alternarEstado(@PathVariable Long id) {
        Libro libro = libroService.obtenerPorId(id);
        if (libro != null) {
            boolean estadoActual = (libro.getActivo() == null) ? true : libro.getActivo();
            libro.setActivo(!estadoActual);
            libroService.guardarLibro(libro);
        }
        return "redirect:/inventario";
    }
}