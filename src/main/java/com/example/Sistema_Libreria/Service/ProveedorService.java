package com.example.Sistema_Libreria.Service;

import com.example.Sistema_Libreria.Model.Proveedor;
import com.example.Sistema_Libreria.Repository.ProveedorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ProveedorService {

    @Autowired
    private ProveedorRepository proveedorRepository;

    public List<Proveedor> listarProveedores() {
        return proveedorRepository.findAll();
    }

    public void guardarProveedor(Proveedor proveedor) {
        proveedorRepository.save(proveedor);
    }

    public Proveedor obtenerPorId(Long id) {
        return proveedorRepository.findById(id).orElse(null);
    }

    public void eliminarProveedor(Long id) {
        proveedorRepository.deleteById(id);
    }

    // --- CORRECCIÓN AQUÍ ---
    public boolean existePorNombre(String nombre) {
        // El repositorio ya devuelve true o false, así que lo retornamos directamente.
        // NO hace falta comparar con != null
        return proveedorRepository.existsByNombre(nombre);
    }
}