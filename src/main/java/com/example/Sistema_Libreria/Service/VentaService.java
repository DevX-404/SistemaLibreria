package com.example.Sistema_Libreria.Service;

import com.example.Sistema_Libreria.Model.Libro;
import com.example.Sistema_Libreria.Model.Venta;
import com.example.Sistema_Libreria.Repository.LibroRepository;
import com.example.Sistema_Libreria.Repository.VentaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class VentaService {

    @Autowired
    private VentaRepository ventaRepository;

    @Autowired
    private LibroRepository libroRepository;

    @Transactional
    public void registrarVenta(Long libroId, Integer cantidad, String tipoEntrega, Double costoEnvio, String direccion) {
        
        // 1. Validaciones
        Libro libro = libroRepository.findById(libroId).orElse(null);
        if (libro == null) throw new RuntimeException("El libro no existe");
        if (libro.getStock() < cantidad) throw new RuntimeException("No hay stock suficiente");

        // 2. Restar Stock
        libro.setStock(libro.getStock() - cantidad);
        libroRepository.save(libro);

        // 3. Calcular Totales
        Double subtotal = libro.getPrecio() * cantidad;
        Double totalFinal = subtotal + (costoEnvio != null ? costoEnvio : 0.0);

        // 4. Crear y Guardar Venta
        Venta venta = new Venta();
        venta.setLibroTitulo(libro.getTitulo());
        venta.setCantidad(cantidad);
        venta.setPrecioUnitario(libro.getPrecio());
        
        // Datos nuevos
        venta.setTipoEntrega(tipoEntrega);
        venta.setCostoEnvio(costoEnvio);
        venta.setTotal(totalFinal); // El total ya incluye el envío
        
        // Si es retiro en tienda, limpiamos la dirección por si acaso
        if ("TIENDA".equals(tipoEntrega)) {
            venta.setDireccion("Retiro en Tienda");
        } else {
            venta.setDireccion(direccion);
        }

        ventaRepository.save(venta);
    }
}