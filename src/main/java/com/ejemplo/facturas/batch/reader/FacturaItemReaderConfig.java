package com.ejemplo.facturas.batch.reader;

import com.ejemplo.facturas.entity.Factura;
import com.ejemplo.facturas.service.FacturaService;
import jakarta.persistence.EntityManagerFactory;
import lombok.extern.slf4j.Slf4j;
import org.springframework.batch.core.configuration.annotation.StepScope;
import org.springframework.batch.item.database.JpaPagingItemReader;
import org.springframework.batch.item.database.builder.JpaPagingItemReaderBuilder;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.time.LocalDate;
import java.util.Map;

@Configuration
@Slf4j
public class FacturaItemReaderConfig {

    @Bean
    @StepScope
    public JpaPagingItemReader<Factura> facturaItemReader(
            EntityManagerFactory entityManagerFactory,
            FacturaService facturaService,
            @Value("#{jobParameters['fecha']}") String fechaParametro
    ) {
        LocalDate fechaProceso = facturaService.resolveProcessingDate(fechaParametro);
        log.info("Configurando reader para FECHA_DE_VENCIMIENTO={}", fechaProceso);

        return new JpaPagingItemReaderBuilder<Factura>()
                .name("facturaItemReader")
                .entityManagerFactory(entityManagerFactory)
                .queryString("SELECT f FROM Factura f WHERE f.fechaVencimiento = :fecha AND f.extraccionPago = 0 ORDER BY f.codigoFactura")
                .parameterValues(Map.of("fecha", fechaProceso))
                .pageSize(100)
                .build();
    }
}
