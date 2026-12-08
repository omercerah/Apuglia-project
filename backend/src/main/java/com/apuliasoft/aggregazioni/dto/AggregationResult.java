package com.apuliasoft.aggregazioni.dto;

import java.util.List;

/**
 * @param columns colonne da mostrare, nell'ordine in cui sono state scelte (in fondo sempre "hours")
 * @param rows    righe aggregate
 */
public record AggregationResult(List<String> columns, List<AggregatedRow> rows) {
}
