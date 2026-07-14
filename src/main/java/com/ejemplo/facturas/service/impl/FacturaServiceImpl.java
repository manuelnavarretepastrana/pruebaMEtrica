package com.ejemplo.facturas.service.impl;

import com.ejemplo.facturas.entity.Factura;
import com.ejemplo.facturas.exception.BatchProcessingException;
import com.ejemplo.facturas.repository.FacturaRepository;
import com.ejemplo.facturas.service.FacturaService;
import com.ejemplo.facturas.util.DateUtils;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.List;

@Service
@Slf4j
public class FacturaServiceImpl implements FacturaService {

    private final FacturaRepository facturaRepository;

    public FacturaServiceImpl(FacturaRepository facturaRepository) {
        this.facturaRepository = facturaRepository;
    }

    @Override
    public LocalDate resolveProcessingDate(String fechaParametro) {
        try {
            LocalDate fechaProceso = DateUtils.resolveDate(fechaParametro);
            log.info("Fecha de proceso resuelta: {}", fechaProceso);
            return fechaProceso;
        } catch (DateTimeParseException ex) {
            throw new BatchProcessingException(
                    "El parámetro 'fecha' debe tener formato yyyy-MM-dd. Valor recibido: " + fechaParametro,
                    ex
            );
        }
    }

    @Override
    public String buildOutputFileName(LocalDate fechaProceso) {
        return "facturas_" + fechaProceso.format(DateUtils.FILE_NAME_FORMATTER) + ".csv";
    }

    @Override
    public List<Factura> findPendingFacturasByDate(LocalDate fechaProceso) {
        return facturaRepository.findByFechaVencimientoAndExtraccionPago(fechaProceso, 0);
    }
}
