package com.example.Sistema_Libreria.Repository;

import com.example.Sistema_Libreria.Model.Venta;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface VentaRepository extends JpaRepository<Venta, Long> {
    
    // NUEVO: Traer las 3 últimas ventas (ordenadas por fecha descendente)
    List<Venta> findTop3ByOrderByFechaDesc();
}