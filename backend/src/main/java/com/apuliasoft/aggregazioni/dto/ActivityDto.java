package com.apuliasoft.aggregazioni.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ActivityDto {

    private ProjectDto project;

    private EmployeeDto employee;

    private LocalDate date;

    private Integer hours;
}
