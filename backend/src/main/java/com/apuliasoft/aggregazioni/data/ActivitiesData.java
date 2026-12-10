package com.apuliasoft.aggregazioni.data;

import com.apuliasoft.aggregazioni.entities.ActivityEntity;
import com.apuliasoft.aggregazioni.entities.EmployeeEntity;
import com.apuliasoft.aggregazioni.entities.ProjectEntity;

import java.time.Instant;
import java.util.List;

public final class ActivitiesData {

    private static final ProjectEntity MARS_ROVER = new ProjectEntity(1L, "Mars Rover");
    private static final ProjectEntity MANHATTAN = new ProjectEntity(2L, "Manhattan");

    private static final EmployeeEntity MARIO = new EmployeeEntity(1L, "Mario");
    private static final EmployeeEntity GIOVANNI = new EmployeeEntity(2L, "Giovanni");
    private static final EmployeeEntity LUCIA = new EmployeeEntity(3L, "Lucia");

    public static final List<ActivityEntity> ACTIVITIES = List.of(
            new ActivityEntity(1L, MARS_ROVER, MARIO, Instant.parse("2021-08-26T22:00:00.000Z"), 5),
            new ActivityEntity(2L, MANHATTAN, GIOVANNI, Instant.parse("2021-08-30T22:00:00.000Z"), 3),
            new ActivityEntity(3L, MARS_ROVER, MARIO, Instant.parse("2021-08-31T22:00:00.000Z"), 3),
            new ActivityEntity(4L, MARS_ROVER, LUCIA, Instant.parse("2021-08-31T22:00:00.000Z"), 3),
            new ActivityEntity(5L, MANHATTAN, MARIO, Instant.parse("2021-08-26T22:00:00.000Z"), 2),
            new ActivityEntity(6L, MANHATTAN, GIOVANNI, Instant.parse("2021-08-31T22:00:00.000Z"), 4)
    );

    private ActivitiesData() {
    }
}
