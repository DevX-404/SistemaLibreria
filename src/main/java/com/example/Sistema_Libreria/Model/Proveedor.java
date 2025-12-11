package com.example.Sistema_Libreria.Model;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "proveedores")
public class Proveedor {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nombre;
    private String contacto;
    private String telefono;
    private String email;

    // Campo para Dar de Baja (Soft Delete)
    // true = Activo, false = Inactivo
    private Boolean activo = true; 
}