package com.example.Sistema_Libreria.Config;

import com.example.Sistema_Libreria.Model.Libro;
import com.example.Sistema_Libreria.Model.Venta;
import com.example.Sistema_Libreria.Repository.LibroRepository;
import com.example.Sistema_Libreria.Repository.VentaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ModelAttribute;

import java.util.List;

@ControllerAdvice // Esto significa: "Aplica esto a todos los Controladores"
public class GlobalDataConfig {

    @Autowired
    private LibroRepository libroRepository;

    @Autowired
    private VentaRepository ventaRepository;

    // 1. Notificaciones de Ventas Recientes (Disponibles en todo el HTML)
    @ModelAttribute("notiVentas")
    public List<Venta> obtenerVentasRecientes() {
        return ventaRepository.findTop3ByOrderByFechaDesc();
    }

    // 2. Notificaciones de Stock Bajo (Menos de 5 unidades)
    @ModelAttribute("notiStock")
    public List<Libro> obtenerStockBajo() {
        return libroRepository.findByStockLessThanAndActivoTrue(5);
    }
}