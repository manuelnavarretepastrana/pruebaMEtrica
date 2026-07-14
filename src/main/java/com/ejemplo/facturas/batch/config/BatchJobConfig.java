package com.ejemplo.facturas.batch.config;

import com.ejemplo.facturas.batch.listener.ExtraccionFacturasJobListener;
import com.ejemplo.facturas.config.BatchProperties;
import com.ejemplo.facturas.entity.Factura;
import org.springframework.batch.core.Job;
import org.springframework.batch.core.Step;
import org.springframework.batch.core.job.builder.JobBuilder;
import org.springframework.batch.core.launch.support.RunIdIncrementer;
import org.springframework.batch.core.repository.JobRepository;
import org.springframework.batch.core.step.builder.StepBuilder;
import org.springframework.batch.item.ItemProcessor;
import org.springframework.batch.item.ItemReader;
import org.springframework.batch.item.ItemWriter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.transaction.PlatformTransactionManager;

@Configuration
public class BatchJobConfig {

    @Bean
    public Job extraerFacturasJob(
            JobRepository jobRepository,
            Step extraerFacturasStep,
            ExtraccionFacturasJobListener jobListener
    ) {
        return new JobBuilder("extraerFacturasJob", jobRepository)
                .incrementer(new RunIdIncrementer())
                .listener(jobListener)
                .start(extraerFacturasStep)
                .build();
    }

    @Bean
    public Step extraerFacturasStep(
            JobRepository jobRepository,
            PlatformTransactionManager transactionManager,
            BatchProperties batchProperties,
            ItemReader<Factura> facturaItemReader,
            ItemProcessor<Factura, Factura> facturaItemProcessor,
            ItemWriter<Factura> facturaCompositeItemWriter
    ) {
        return new StepBuilder("extraerFacturasStep", jobRepository)
                .<Factura, Factura>chunk(batchProperties.getChunkSize(), transactionManager)
                .reader(facturaItemReader)
                .processor(facturaItemProcessor)
                .writer(facturaCompositeItemWriter)
                .build();
    }
}
