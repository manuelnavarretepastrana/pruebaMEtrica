package com.ejemplo.facturas.config;

import lombok.Getter;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties(prefix = "app.batch")
@Getter
@Setter
public class BatchProperties {

    private Integer chunkSize = 100;
    private String outputDir = "output";
}
