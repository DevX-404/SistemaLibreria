package com.example.Sistema_Libreria.Controller;

import com.example.Sistema_Libreria.Model.Libro;
import com.example.Sistema_Libreria.Service.LibroService;
import com.example.Sistema_Libreria.Service.VentaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class CatalogoController {

    @Autowired
    private LibroService libroService;

    @Autowired
    private VentaService ventaService;

    // 1. Ver Catálogo (Página Principal)
    @GetMapping("/") 
    public String verCatalogo(Model model, @RequestParam(required = false) String palabraClave) {
        
        // --- CAMBIO CLAVE: Usamos el método que solo trae libros ACTIVOS ---
        // Esto asegura que lo que diste de baja no aparezca aquí.
        model.addAttribute("libros", libroService.listarLibrosParaCatalogo(palabraClave));
        
        model.addAttribute("palabraClave", palabraClave);
        return "catalogo"; 
    }

    // 2. Mostrar Checkout
    @GetMapping("/comprar/{id}")
    public String mostrarCheckout(@PathVariable Long id, Model model) {
        Libro libro = libroService.obtenerPorId(id);
        
        // Seguridad extra: Si alguien intenta comprar un libro dado de baja por link directo,
        // o si el libro no existe, lo redirigimos a la página principal.
        if (libro == null || (libro.getActivo() != null && !libro.getActivo())) {
            return "redirect:/"; // Lo expulsamos a la tienda
        }
        
        model.addAttribute("libro", libro);
        return "checkout"; 
    }

    // 3. Procesar Compra Online
    @PostMapping("/procesarCompraOnline")
    public String procesarCompra(
            @RequestParam Long idLibro, 
            @RequestParam Integer cantidad,
            @RequestParam String tipoEntrega, 
            @RequestParam(required = false, defaultValue = "0") Double zonaDelivery, 
            @RequestParam(required = false) String direccion 
    ) {
        ventaService.registrarVenta(idLibro, cantidad, tipoEntrega, zonaDelivery, direccion);
        return "redirect:/?exito=true"; 
    }
}