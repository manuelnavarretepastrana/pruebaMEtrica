package com.ejemplo.facturas.batch.processor;

import com.ejemplo.facturas.entity.Factura;
import lombok.extern.slf4j.Slf4j;
import org.springframework.batch.item.ItemProcessor;
import org.springframework.stereotype.Component;

@Component
@Slf4j
public class FacturaItemProcessor implements ItemProcessor<Factura, Factura> {

    @Override
    public Factura process(Factura item) {
        log.debug("Procesando factura {}", item.getCodigoFactura());
        return item;
    }
}
