package com.ejemplo.facturas.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "FACTURA")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Factura {

    @Column(name = "CODIGO_DE_PROVEEDOR", nullable = false, length = 7)
    private String codigoProveedor;

    @Id
    @Column(name = "CODIGO_DE_FACTURA", nullable = false, length = 20)
    private String codigoFactura;

    @Column(name = "IMPORTE", nullable = false, precision = 15, scale = 2)
    private BigDecimal importe;

    @Column(name = "DIVISA", nullable = false, length = 3)
    private String divisa;

    @Column(name = "FECHA_DE_VENCIMIENTO", nullable = false)
    private LocalDate fechaVencimiento;

    @Column(name = "ESTADO", nullable = false, length = 20)
    private String estado;

    @Column(name = "EXTRACCION_PAGO", nullable = false)
    private Integer extraccionPago;

    @Column(name = "IBAN", nullable = false, length = 20)
    private String iban;
}
