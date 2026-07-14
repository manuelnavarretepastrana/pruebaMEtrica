package com.ejemplo.facturas.service;

import com.ejemplo.facturas.entity.Factura;

import java.time.LocalDate;
import java.util.List;

public interface FacturaService {

    LocalDate resolveProcessingDate(String fechaParametro);

    String buildOutputFileName(LocalDate fechaProceso);

    List<Factura> findPendingFacturasByDate(LocalDate fechaProceso);
}
