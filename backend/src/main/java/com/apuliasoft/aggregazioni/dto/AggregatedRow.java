package com.apuliasoft.aggregazioni.dto;

import com.fasterxml.jackson.annotation.JsonInclude;

import java.time.LocalDate;

/**
 * Una riga del risultato. I campi non usati nell'aggregazione restano null e non vengono serializzati.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
public record AggregatedRow(Project project, Employee employee, LocalDate date, int hours) {
}
