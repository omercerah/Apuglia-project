package com.apuliasoft.aggregazioni.services.activities;

import com.apuliasoft.aggregazioni.data.ActivitiesData;
import com.apuliasoft.aggregazioni.dto.Activity;
import com.apuliasoft.aggregazioni.dto.AggregatedRow;
import com.apuliasoft.aggregazioni.dto.AggregationResult;
import com.apuliasoft.aggregazioni.dto.GroupField;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class ActivitiesServiceImpl implements ActivitiesService {

    private static final String HOURS_COLUMN = "hours";

    private final ZoneId zone;

    public ActivitiesServiceImpl(@Value("${aggregazioni.zone}") String zone) {
        this.zone = ZoneId.of(zone);
    }

    @Override
    public AggregationResult aggregate(List<GroupField> groupBy) {
        List<Activity> activities = ActivitiesData.ACTIVITIES;

        if (groupBy.isEmpty()) {
            List<GroupField> allFields = List.of(GroupField.values());
            List<AggregatedRow> rows = activities.stream()
                    .map(activity -> toRow(activity, allFields, activity.hours()))
                    .toList();
            return new AggregationResult(columnsOf(allFields), rows);
        }

        List<AggregatedRow> rows = new ArrayList<>();
        groupRecursively(activities, groupBy, 0, rows);
        return new AggregationResult(columnsOf(groupBy), rows);
    }

    /**
     * Raggruppa per il campo al livello corrente, poi, dentro ogni gruppo, per il campo successivo.
     * I gruppi mantengono l'ordine di prima apparizione nei dati (LinkedHashMap), così l'ordine
     * di scelta dei campi determina l'ordinamento delle righe.
     */
    private void groupRecursively(List<Activity> activities, List<GroupField> groupBy, int level,
                                  List<AggregatedRow> rows) {
        if (level == groupBy.size()) {
            int totalHours = activities.stream().mapToInt(Activity::hours).sum();
            rows.add(toRow(activities.get(0), groupBy, totalHours));
            return;
        }

        GroupField field = groupBy.get(level);
        activities.stream()
                .collect(Collectors.groupingBy(activity -> keyOf(activity, field), LinkedHashMap::new, Collectors.toList()))
                .values()
                .forEach(group -> groupRecursively(group, groupBy, level + 1, rows));
    }

    private Object keyOf(Activity activity, GroupField field) {
        return switch (field) {
            case PROJECT -> activity.project();
            case EMPLOYEE -> activity.employee();
            case DATE -> localDateOf(activity);
        };
    }

    /**
     * Tutte le attività di un gruppo condividono i valori dei campi aggregati,
     * quindi la prima attività del gruppo basta per costruire la riga.
     */
    private AggregatedRow toRow(Activity activity, List<GroupField> fields, int hours) {
        return new AggregatedRow(
                fields.contains(GroupField.PROJECT) ? activity.project() : null,
                fields.contains(GroupField.EMPLOYEE) ? activity.employee() : null,
                fields.contains(GroupField.DATE) ? localDateOf(activity) : null,
                hours
        );
    }

    private LocalDate localDateOf(Activity activity) {
        return activity.date().atZone(zone).toLocalDate();
    }

    private static List<String> columnsOf(List<GroupField> fields) {
        List<String> columns = new ArrayList<>(fields.stream().map(GroupField::getKey).toList());
        columns.add(HOURS_COLUMN);
        return columns;
    }
}
