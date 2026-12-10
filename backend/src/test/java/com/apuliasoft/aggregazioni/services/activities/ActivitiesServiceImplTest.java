package com.apuliasoft.aggregazioni.services.activities;

import com.apuliasoft.aggregazioni.dto.ActivityDto;
import com.apuliasoft.aggregazioni.dto.GroupField;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.List;

import static com.apuliasoft.aggregazioni.dto.GroupField.DATE;
import static com.apuliasoft.aggregazioni.dto.GroupField.EMPLOYEE;
import static com.apuliasoft.aggregazioni.dto.GroupField.PROJECT;
import static org.assertj.core.api.Assertions.assertThat;

class ActivitiesServiceImplTest {

    private final ActivitiesService service = new ActivitiesServiceImpl("Europe/Rome");

    @Test
    void withoutGroupingReturnsAllActivitiesWithLocalDates() {
        List<ActivityDto> result = service.getActivities(List.of());

        assertThat(result).hasSize(6);
        assertThat(result.get(0).getDate()).isEqualTo(LocalDate.of(2021, 8, 27));
    }

    @Test
    void groupByProject() {
        List<ActivityDto> result = service.getActivities(List.of(PROJECT));

        assertThat(describe(result, PROJECT)).containsExactly("Mars Rover 11", "Manhattan 9");
        assertThat(result.get(0).getEmployee()).isNull();
        assertThat(result.get(0).getDate()).isNull();
    }

    @Test
    void groupByProjectThenEmployee() {
        List<ActivityDto> result = service.getActivities(List.of(PROJECT, EMPLOYEE));

        assertThat(describe(result, PROJECT, EMPLOYEE)).containsExactly(
                "Mars Rover Mario 8",
                "Mars Rover Lucia 3",
                "Manhattan Giovanni 7",
                "Manhattan Mario 2");
    }

    @Test
    void groupByEmployeeThenProject() {
        List<ActivityDto> result = service.getActivities(List.of(EMPLOYEE, PROJECT));

        assertThat(describe(result, EMPLOYEE, PROJECT)).containsExactly(
                "Mario Mars Rover 8",
                "Mario Manhattan 2",
                "Giovanni Manhattan 7",
                "Lucia Mars Rover 3");
    }

    @Test
    void groupByDateUsesLocalDay() {
        List<ActivityDto> result = service.getActivities(List.of(DATE));

        assertThat(describe(result, DATE)).containsExactly("2021-08-27 7", "2021-08-31 3", "2021-09-01 10");
    }

    private static List<String> describe(List<ActivityDto> activities, GroupField... fields) {
        return activities.stream().map(activity -> describe(activity, fields)).toList();
    }

    private static String describe(ActivityDto activity, GroupField... fields) {
        StringBuilder sb = new StringBuilder();
        for (GroupField field : fields) {
            sb.append(switch (field) {
                case PROJECT -> activity.getProject().getName();
                case EMPLOYEE -> activity.getEmployee().getName();
                case DATE -> activity.getDate().toString();
            }).append(' ');
        }
        return sb.append(activity.getHours()).toString();
    }
}
