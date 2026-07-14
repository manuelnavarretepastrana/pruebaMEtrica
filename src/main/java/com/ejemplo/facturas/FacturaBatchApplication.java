package com.ejemplo.facturas;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.ConfigurationPropertiesScan;

@SpringBootApplication
@ConfigurationPropertiesScan
public class FacturaBatchApplication {

    public static void main(String[] args) {
        SpringApplication.run(FacturaBatchApplication.class, args);
    }
}
