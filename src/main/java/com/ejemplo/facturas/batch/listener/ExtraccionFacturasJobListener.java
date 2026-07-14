package com.ejemplo.facturas.batch.listener;

import lombok.extern.slf4j.Slf4j;
import org.springframework.batch.core.BatchStatus;
import org.springframework.batch.core.JobExecution;
import org.springframework.batch.core.JobExecutionListener;
import org.springframework.stereotype.Component;

@Component
@Slf4j
public class ExtraccionFacturasJobListener implements JobExecutionListener {

    @Override
    public void beforeJob(JobExecution jobExecution) {
        String fecha = jobExecution.getJobParameters().getString("fecha");
        log.info("Iniciando job extraerFacturasJob con parámetro fecha={}", fecha);
    }

    @Override
    public void afterJob(JobExecution jobExecution) {
        BatchStatus status = jobExecution.getStatus();
        if (BatchStatus.COMPLETED.equals(status)) {
            log.info("Job extraerFacturasJob completado correctamente.");
            return;
        }
        log.error("Job extraerFacturasJob finalizado con estado {}", status);
    }
}
