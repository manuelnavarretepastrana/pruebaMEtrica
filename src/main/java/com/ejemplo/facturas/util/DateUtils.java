package com.ejemplo.facturas.util;

import lombok.experimental.UtilityClass;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

@UtilityClass
public class DateUtils {

    public static final DateTimeFormatter JOB_PARAMETER_FORMATTER = DateTimeFormatter.ISO_LOCAL_DATE;
    public static final DateTimeFormatter FILE_NAME_FORMATTER = DateTimeFormatter.BASIC_ISO_DATE;

    public static LocalDate resolveDate(String fechaParametro) {
        if (fechaParametro == null || fechaParametro.isBlank()) {
            return LocalDate.now();
        }
        return LocalDate.parse(fechaParametro, JOB_PARAMETER_FORMATTER);
    }
}
