package com.apuliasoft.aggregazioni.entities;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.Instant;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ActivityEntity {

    private Long id;

    private ProjectEntity project;

    private EmployeeEntity employee;

    private Instant date;

    private Integer hours;
}
