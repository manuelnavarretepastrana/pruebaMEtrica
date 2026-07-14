package com.ejemplo.facturas.repository;

import com.ejemplo.facturas.entity.Factura;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;

public interface FacturaRepository extends JpaRepository<Factura, String> {

    List<Factura> findByFechaVencimientoAndExtraccionPago(LocalDate fechaVencimiento, Integer extraccionPago);
}
