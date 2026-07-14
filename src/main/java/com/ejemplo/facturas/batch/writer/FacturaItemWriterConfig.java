package com.ejemplo.facturas.batch.writer;

import com.ejemplo.facturas.config.BatchProperties;
import com.ejemplo.facturas.entity.Factura;
import com.ejemplo.facturas.service.FacturaService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.batch.core.configuration.annotation.StepScope;
import org.springframework.batch.item.database.JdbcBatchItemWriter;
import org.springframework.batch.item.database.builder.JdbcBatchItemWriterBuilder;
import org.springframework.batch.item.file.FlatFileItemWriter;
import org.springframework.batch.item.file.builder.FlatFileItemWriterBuilder;
import org.springframework.batch.item.file.transform.BeanWrapperFieldExtractor;
import org.springframework.batch.item.file.transform.DelimitedLineAggregator;
import org.springframework.batch.item.support.CompositeItemWriter;
import org.springframework.batch.item.support.builder.CompositeItemWriterBuilder;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.io.FileSystemResource;

import javax.sql.DataSource;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDate;

@Configuration
@Slf4j
public class FacturaItemWriterConfig {

    @Bean
    @StepScope
    public CompositeItemWriter<Factura> facturaCompositeItemWriter(
            FlatFileItemWriter<Factura> facturaCsvItemWriter,
            JdbcBatchItemWriter<Factura> facturaUpdateItemWriter
    ) {
        return new CompositeItemWriterBuilder<Factura>()
                .delegates(facturaCsvItemWriter, facturaUpdateItemWriter)
                .build();
    }

    @Bean
    @StepScope
    public FlatFileItemWriter<Factura> facturaCsvItemWriter(
            BatchProperties batchProperties,
            FacturaService facturaService,
            @Value("#{jobParameters['fecha']}") String fechaParametro
    ) {
        LocalDate fechaProceso = facturaService.resolveProcessingDate(fechaParametro);
        String fileName = facturaService.buildOutputFileName(fechaProceso);
        Path outputDir = Path.of(batchProperties.getOutputDir());
        Path outputFilePath = outputDir.resolve(fileName);

        try {
            Files.createDirectories(outputDir);
        } catch (Exception ex) {
            throw new IllegalStateException("No se pudo crear el directorio de salida: " + outputDir, ex);
        }

        log.info("Generando fichero CSV en {}", outputFilePath.toAbsolutePath());
        return new FlatFileItemWriterBuilder<Factura>()
                .name("facturaCsvItemWriter")
                .resource(new FileSystemResource(outputFilePath))
                .lineAggregator(facturaLineAggregator())
                .headerCallback(writer -> writer.write(
                        "CODIGO_DE_PROVEEDOR;CODIGO_DE_FACTURA;IMPORTE;DIVISA;FECHA_DE_VENCIMIENTO;ESTADO;IBAN"
                ))
                .build();
    }

    @Bean
    public JdbcBatchItemWriter<Factura> facturaUpdateItemWriter(DataSource dataSource) {
        return new JdbcBatchItemWriterBuilder<Factura>()
                .dataSource(dataSource)
                .sql("UPDATE FACTURA SET EXTRACCION_PAGO = 1 WHERE CODIGO_DE_FACTURA = :codigoFactura AND EXTRACCION_PAGO = 0")
                .beanMapped()
                .build();
    }

    private DelimitedLineAggregator<Factura> facturaLineAggregator() {
        BeanWrapperFieldExtractor<Factura> fieldExtractor = new BeanWrapperFieldExtractor<>();
        fieldExtractor.setNames(new String[]{
                "codigoProveedor",
                "codigoFactura",
                "importe",
                "divisa",
                "fechaVencimiento",
                "estado",
                "iban"
        });

        DelimitedLineAggregator<Factura> lineAggregator = new DelimitedLineAggregator<>();
        lineAggregator.setDelimiter(";");
        lineAggregator.setFieldExtractor(fieldExtractor);
        return lineAggregator;
    }
}
