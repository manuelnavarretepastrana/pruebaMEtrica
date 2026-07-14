package com.ejemplo.facturas.dto;

import com.ejemplo.facturas.entity.Factura;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDate;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class FacturaCsvDto {

    private String codigoProveedor;
    private String codigoFactura;
    private BigDecimal importe;
    private String divisa;
    private LocalDate fechaVencimiento;
    private String estado;
    private String iban;

    public static FacturaCsvDto fromEntity(Factura factura) {
        return FacturaCsvDto.builder()
                .codigoProveedor(factura.getCodigoProveedor())
                .codigoFactura(factura.getCodigoFactura())
                .importe(factura.getImporte())
                .divisa(factura.getDivisa())
                .fechaVencimiento(factura.getFechaVencimiento())
                .estado(factura.getEstado())
                .iban(factura.getIban())
                .build();
    }
}
