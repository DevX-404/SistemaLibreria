package com.example.Sistema_Libreria.Controller;

import com.example.Sistema_Libreria.Model.Libro;
import com.example.Sistema_Libreria.Model.Venta;
import com.example.Sistema_Libreria.Service.LibroService;
import com.example.Sistema_Libreria.Service.VentaService;
import com.example.Sistema_Libreria.Service.ReporteExcel;
import com.example.Sistema_Libreria.Repository.VentaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

@Controller
public class VentaController {

    @Autowired
    private LibroService libroService;

    @Autowired
    private VentaService ventaService;
    
    @Autowired
    private VentaRepository ventaRepository;

    // 1. Mostrar formulario de venta (Para el Admin en Mostrador)
    @GetMapping("/vender/{id}")
    public String mostrarFormularioVenta(@PathVariable Long id, Model model) {
        Libro libro = libroService.obtenerPorId(id);
        model.addAttribute("libro", libro);
        return "vender"; 
    }

    // 2. Procesar venta (AQUÍ ESTABA EL ERROR)
    @PostMapping("/procesarVenta")
    public String procesarVenta(@RequestParam Long idLibro, @RequestParam Integer cantidad) {
        
        // --- CORRECCIÓN: Enviamos los 5 datos obligatorios ---
        // ID, Cantidad, Tipo="TIENDA", Costo=0.0, Dirección="Mostrador"
        ventaService.registrarVenta(idLibro, cantidad, "TIENDA", 0.0, "Venta en Mostrador");
        
        // Redirigimos al Punto de Venta para seguir vendiendo rápido
        return "redirect:/punto-venta"; 
    }

    // 3. Ver Reportes en Pantalla
    @GetMapping("/reportes")
    public String verReportes(Model model) {
        List<Venta> listaVentas = ventaRepository.findAll();
        model.addAttribute("listaVentas", listaVentas);
        
        Double gananciaTotal = listaVentas.stream().mapToDouble(Venta::getTotal).sum();
        model.addAttribute("gananciaTotal", gananciaTotal);
        
        return "reportes"; 
    }

    // 4. Descargar Excel
    @GetMapping("/reportes/exportar")
    public void exportarAExcel(HttpServletResponse response) throws IOException {
        response.setContentType("application/octet-stream");
        DateFormat dateFormatter = new SimpleDateFormat("yyyy-MM-dd_HH-mm");
        String currentDateTime = dateFormatter.format(new Date());

        String headerKey = "Content-Disposition";
        String headerValue = "attachment; filename=Reporte_Ventas_" + currentDateTime + ".xlsx";
        response.setHeader(headerKey, headerValue);

        List<Venta> listaVentas = ventaRepository.findAll();
        ReporteExcel exporter = new ReporteExcel(listaVentas);
        exporter.export(response);
    }
}