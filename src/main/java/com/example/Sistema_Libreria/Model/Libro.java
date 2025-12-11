package com.example.Sistema_Libreria.Model;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "libros")
public class Libro {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String titulo;
    private String autor;
    private String categoria;
    private Integer stock;
    private Double precio;

    @Column(length = 500)
    private String imagenUrl;

    @Column(columnDefinition = "TEXT") 
    private String sinopsis;

    // NUEVO CAMPO: Para dar de baja (Soft Delete)
    // true = Visible/Habilitado
    // false = Dado de baja/Oculto
    private Boolean activo = true; 
}