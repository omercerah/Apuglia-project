package com.apuliasoft.aggregazioni.data;

import com.apuliasoft.aggregazioni.dto.Activity;
import com.apuliasoft.aggregazioni.dto.Employee;
import com.apuliasoft.aggregazioni.dto.Project;

import java.time.Instant;
import java.util.List;

/**
 * Simula il database: le attività della traccia di progetto tenute in una variabile in memoria.
 */
public final class ActivitiesData {

    private static final Project MARS_ROVER = new Project(1, "Mars Rover");
    private static final Project MANHATTAN = new Project(2, "Manhattan");

    private static final Employee MARIO = new Employee(1, "Mario");
    private static final Employee GIOVANNI = new Employee(2, "Giovanni");
    private static final Employee LUCIA = new Employee(3, "Lucia");

    public static final List<Activity> ACTIVITIES = List.of(
            new Activity(MARS_ROVER, MARIO, Instant.parse("2021-08-26T22:00:00.000Z"), 5),
            new Activity(MANHATTAN, GIOVANNI, Instant.parse("2021-08-30T22:00:00.000Z"), 3),
            new Activity(MARS_ROVER, MARIO, Instant.parse("2021-08-31T22:00:00.000Z"), 3),
            new Activity(MARS_ROVER, LUCIA, Instant.parse("2021-08-31T22:00:00.000Z"), 3),
            new Activity(MANHATTAN, MARIO, Instant.parse("2021-08-26T22:00:00.000Z"), 2),
            new Activity(MANHATTAN, GIOVANNI, Instant.parse("2021-08-31T22:00:00.000Z"), 4)
    );

    private ActivitiesData() {
    }
}
