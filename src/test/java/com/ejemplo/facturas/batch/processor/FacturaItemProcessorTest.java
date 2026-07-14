package com.ejemplo.facturas.batch.processor;

import com.ejemplo.facturas.entity.Factura;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.assertSame;

class FacturaItemProcessorTest {

    private final FacturaItemProcessor processor = new FacturaItemProcessor();

    @Test
    void shouldReturnSameFacturaWithoutTransformation() throws Exception {
        Factura factura = Factura.builder()
                .codigoProveedor("PROV001")
                .codigoFactura("FAC-1")
                .importe(BigDecimal.TEN)
                .divisa("EUR")
                .fechaVencimiento(LocalDate.of(2026, 7, 14))
                .estado("PENDIENTE")
                .extraccionPago(0)
                .iban("ES9100491500051234")
                .build();

        Factura result = processor.process(factura);
        assertSame(factura, result);
    }
}
