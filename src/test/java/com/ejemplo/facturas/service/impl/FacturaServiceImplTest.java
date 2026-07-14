package com.ejemplo.facturas.service.impl;

import com.ejemplo.facturas.entity.Factura;
import com.ejemplo.facturas.exception.BatchProcessingException;
import com.ejemplo.facturas.repository.FacturaRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class FacturaServiceImplTest {

    @Mock
    private FacturaRepository facturaRepository;

    @InjectMocks
    private FacturaServiceImpl facturaService;

    @Test
    void shouldResolveCurrentDateWhenParameterIsNull() {
        LocalDate actual = facturaService.resolveProcessingDate(null);
        assertEquals(LocalDate.now(), actual);
    }

    @Test
    void shouldResolveDateWhenParameterIsValid() {
        LocalDate actual = facturaService.resolveProcessingDate("2026-07-14");
        assertEquals(LocalDate.of(2026, 7, 14), actual);
    }

    @Test
    void shouldThrowWhenDateParameterIsInvalid() {
        assertThrows(BatchProcessingException.class, () -> facturaService.resolveProcessingDate("14/07/2026"));
    }

    @Test
    void shouldFindPendingFacturasByDate() {
        LocalDate fecha = LocalDate.of(2026, 7, 14);
        List<Factura> expected = List.of(Factura.builder().codigoFactura("FAC-1").build());
        when(facturaRepository.findByFechaVencimientoAndExtraccionPago(fecha, 0)).thenReturn(expected);

        List<Factura> actual = facturaService.findPendingFacturasByDate(fecha);

        assertEquals(expected, actual);
        verify(facturaRepository).findByFechaVencimientoAndExtraccionPago(fecha, 0);
    }
}
