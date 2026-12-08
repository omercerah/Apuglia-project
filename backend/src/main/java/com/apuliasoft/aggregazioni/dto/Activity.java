package com.apuliasoft.aggregazioni.dto;

import java.time.Instant;

public record Activity(Project project, Employee employee, Instant date, int hours) {
}
