package com.apuliasoft.aggregazioni.services.activities;

import com.apuliasoft.aggregazioni.dto.AggregatedRow;
import com.apuliasoft.aggregazioni.dto.AggregationResult;
import com.apuliasoft.aggregazioni.dto.GroupField;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.List;

import static com.apuliasoft.aggregazioni.dto.GroupField.DATE;
import static com.apuliasoft.aggregazioni.dto.GroupField.EMPLOYEE;
import static com.apuliasoft.aggregazioni.dto.GroupField.PROJECT;
import static org.assertj.core.api.Assertions.assertThat;

/**
 * Verifica gli esempi della traccia di progetto.
 */
class ActivitiesServiceImplTest {

    private final ActivitiesService service = new ActivitiesServiceImpl("Europe/Rome");

    @Test
    void withoutGroupingReturnsAllActivitiesWithLocalDates() {
        AggregationResult result = service.aggregate(List.of());

        assertThat(result.columns()).containsExactly("project", "employee", "date", "hours");
        assertThat(result.rows()).hasSize(6);
        assertThat(result.rows().get(0).date()).isEqualTo(LocalDate.of(2021, 8, 27));
    }

    @Test
    void groupByProject() {
        AggregationResult result = service.aggregate(List.of(PROJECT));

        assertThat(result.columns()).containsExactly("project", "hours");
        assertThat(describe(result, PROJECT)).containsExactly("Mars Rover 11", "Manhattan 9");
    }

    @Test
    void groupByProjectThenEmployee() {
        AggregationResult result = service.aggregate(List.of(PROJECT, EMPLOYEE));

        assertThat(result.columns()).containsExactly("project", "employee", "hours");
        assertThat(describe(result, PROJECT, EMPLOYEE)).containsExactly(
                "Mars Rover Mario 8",
                "Mars Rover Lucia 3",
                "Manhattan Giovanni 7",
                "Manhattan Mario 2");
    }

    @Test
    void groupByEmployeeThenProject() {
        AggregationResult result = service.aggregate(List.of(EMPLOYEE, PROJECT));

        assertThat(result.columns()).containsExactly("employee", "project", "hours");
        assertThat(describe(result, EMPLOYEE, PROJECT)).containsExactly(
                "Mario Mars Rover 8",
                "Mario Manhattan 2",
                "Giovanni Manhattan 7",
                "Lucia Mars Rover 3");
    }

    @Test
    void groupByDateUsesLocalDay() {
        AggregationResult result = service.aggregate(List.of(DATE));

        assertThat(describe(result, DATE)).containsExactly("2021-08-27 7", "2021-08-31 3", "2021-09-01 10");
    }

    private static List<String> describe(AggregationResult result, GroupField... fields) {
        return result.rows().stream().map(row -> describe(row, fields)).toList();
    }

    private static String describe(AggregatedRow row, GroupField... fields) {
        StringBuilder sb = new StringBuilder();
        for (GroupField field : fields) {
            sb.append(switch (field) {
                case PROJECT -> row.project().name();
                case EMPLOYEE -> row.employee().name();
                case DATE -> row.date().toString();
            }).append(' ');
        }
        return sb.append(row.hours()).toString();
    }
}
