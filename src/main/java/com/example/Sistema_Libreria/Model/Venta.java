package com.example.Sistema_Libreria.Model;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;

@Data
@Entity
@Table(name = "ventas")
public class Venta {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private LocalDateTime fecha;

    private String libroTitulo;
    
    private Integer cantidad;
    
    private Double precioUnitario; 
    
    private Double total;

    // --- NUEVOS CAMPOS PARA DELIVERY ---
    
    private String tipoEntrega; // "TIENDA" o "DELIVERY"
    
    private Double costoEnvio;  // 0.0 o 7.0, 8.0, etc.
    
    private String direccion;   // "Av. Balta 123"
    
    @PrePersist
    public void asignarFecha() {
        this.fecha = LocalDateTime.now();
    }
}