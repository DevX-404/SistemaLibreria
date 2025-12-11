package com.example.Sistema_Libreria.Controller;

import com.example.Sistema_Libreria.Model.Proveedor;
import com.example.Sistema_Libreria.Service.ProveedorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/proveedores")
public class ProveedorController {

    @Autowired
    private ProveedorService proveedorService;

    // 1. Listar Proveedores
    @GetMapping
    public String listarProveedores(Model model) {
        model.addAttribute("listaProveedores", proveedorService.listarProveedores());
        return "proveedores"; // Busca templates/proveedores.html
    }

    // 2. Mostrar Formulario Nuevo
    @GetMapping("/nuevo")
    public String mostrarFormulario(Model model) {
        model.addAttribute("proveedor", new Proveedor());
        return "formulario_proveedor"; // Busca templates/formulario_proveedor.html
    }

    // 3. Guardar Proveedor (Con Validación de Duplicados)
    @PostMapping("/guardar")
    public String guardarProveedor(@ModelAttribute Proveedor proveedor, Model model) {
        
        // --- VALIDACIÓN DE DUPLICADOS ---
        // Si es un registro NUEVO (id es null) Y el nombre ya existe en la base de datos...
        if (proveedor.getId() == null && proveedorService.existePorNombre(proveedor.getNombre())) {
            // Agregamos un mensaje de error al modelo para mostrarlo en el HTML
            model.addAttribute("mensajeError", "⚠️ Error: La empresa '" + proveedor.getNombre() + "' ya está registrada.");
            
            // NO guardamos y regresamos al mismo formulario para que corrija
            return "formulario_proveedor"; 
        }

        // Lógica para asegurar el estado "Activo"
        if (proveedor.getId() == null) {
            proveedor.setActivo(true);
        }
        if (proveedor.getActivo() == null) {
            proveedor.setActivo(true);
        }
        
        proveedorService.guardarProveedor(proveedor);
        return "redirect:/proveedores";
    }

    // 4. Editar (Cargar datos en el formulario)
    @GetMapping("/editar/{id}")
    public String editarProveedor(@PathVariable Long id, Model model) {
        model.addAttribute("proveedor", proveedorService.obtenerPorId(id));
        return "formulario_proveedor";
    }

    // 5. DAR DE BAJA / HABILITAR (Soft Delete)
    @GetMapping("/baja/{id}")
    public String darDeBaja(@PathVariable Long id) {
        Proveedor p = proveedorService.obtenerPorId(id);
        if (p != null) {
            boolean estadoActual = (p.getActivo() == null) ? true : p.getActivo();
            p.setActivo(!estadoActual);
            proveedorService.guardarProveedor(p);
        }
        return "redirect:/proveedores";
    }
    
    // 6. Eliminar Definitivamente
    @GetMapping("/eliminar/{id}")
    public String eliminarProveedor(@PathVariable Long id) {
        proveedorService.eliminarProveedor(id);
        return "redirect:/proveedores";
    }
}