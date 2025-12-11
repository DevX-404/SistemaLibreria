package com.example.Sistema_Libreria.Repository;

import com.example.Sistema_Libreria.Model.Libro;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface LibroRepository extends JpaRepository<Libro, Long> {
    
    // 1. BUSCADOR ADMIN (Trae todo: activos e inactivos)
    List<Libro> findByTituloContainingIgnoreCaseOrCategoriaContainingIgnoreCaseOrAutorContainingIgnoreCase(String titulo, String categoria, String autor);

    // 2. BUSCADOR PÚBLICO / CATÁLOGO (Solo trae activos)
    // Usamos SQL personalizado para asegurarnos que filtre bien
    @Query("SELECT l FROM Libro l WHERE l.activo = true AND (LOWER(l.titulo) LIKE LOWER(CONCAT('%', :keyword, '%')) OR LOWER(l.categoria) LIKE LOWER(CONCAT('%', :keyword, '%')) OR LOWER(l.autor) LIKE LOWER(CONCAT('%', :keyword, '%')))")
    List<Libro> buscarEnCatalogo(String keyword);

    // 3. LISTAR TODOS LOS ACTIVOS (Para cuando entras a la tienda sin buscar nada)
    List<Libro> findByActivoTrue();

    // 4. ALERTAS DE STOCK (Solo activos)
    List<Libro> findByStockLessThanAndActivoTrue(Integer stockMinimo);
}