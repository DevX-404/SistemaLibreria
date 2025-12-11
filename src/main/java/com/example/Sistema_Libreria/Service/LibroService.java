package com.example.Sistema_Libreria.Service;

import com.example.Sistema_Libreria.Model.Libro;
import com.example.Sistema_Libreria.Repository.LibroRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class LibroService {

    @Autowired
    private LibroRepository libroRepository;

    // --- 1. MÉTODOS PARA EL ADMINISTRADOR (Ve todo: Activos e Inactivos) ---
    
    public List<Libro> listarLibros(String palabraClave) {
        if (palabraClave != null) {
            // Busca en todo, sin importar si está de baja
            return libroRepository.findByTituloContainingIgnoreCaseOrCategoriaContainingIgnoreCaseOrAutorContainingIgnoreCase(palabraClave, palabraClave, palabraClave);
        }
        // Trae la lista completa para el inventario
        return libroRepository.findAll();
    }

    // --- 2. MÉTODOS PARA EL CLIENTE / CATÁLOGO (Solo ve Activos) ---
    
    public List<Libro> listarLibrosParaCatalogo(String palabraClave) {
        if (palabraClave != null && !palabraClave.isEmpty()) {
            // Si el cliente busca algo, usamos el buscador especial que filtra solo los activos
            return libroRepository.buscarEnCatalogo(palabraClave);
        }
        // Si entra a la tienda sin buscar, traemos solo los activos
        return libroRepository.findByActivoTrue();
    }

    // --- 3. MÉTODOS COMUNES (Guardar, Buscar ID, Eliminar) ---

    public void guardarLibro(Libro libro) {
        libroRepository.save(libro);
    }

    public Libro obtenerPorId(Long id) {
        return libroRepository.findById(id).orElse(null);
    }

    public void eliminarLibro(Long id) {
        libroRepository.deleteById(id);
    }
}