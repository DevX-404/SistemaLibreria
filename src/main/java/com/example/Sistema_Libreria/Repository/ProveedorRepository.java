package com.example.Sistema_Libreria.Repository;

import com.example.Sistema_Libreria.Model.Proveedor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProveedorRepository extends JpaRepository<Proveedor, Long> {
    
    // CORRECCIÓN CLAVE: El tipo de retorno debe ser 'boolean', NO 'Proveedor'
    boolean existsByNombre(String nombre);
}