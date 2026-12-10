package com.apuliasoft.aggregazioni.services.activities;

import com.apuliasoft.aggregazioni.data.ActivitiesData;
import com.apuliasoft.aggregazioni.dto.ActivityDto;
import com.apuliasoft.aggregazioni.dto.GroupField;
import com.apuliasoft.aggregazioni.services.activities.mappers.ActivitiesEntitiesToDtoMapper;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.time.ZoneId;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class ActivitiesServiceImpl implements ActivitiesService {

    private final ActivitiesEntitiesToDtoMapper activitiesEntitiesToDtoMapper = new ActivitiesEntitiesToDtoMapper();

    private final ZoneId zone;

    public ActivitiesServiceImpl(@Value("${aggregazioni.zone}") String zone) {
        this.zone = ZoneId.of(zone);
    }

    @Override
    public List<ActivityDto> getActivities(List<GroupField> groupBy) {
        List<ActivityDto> activities = activitiesEntitiesToDtoMapper.activityEntityListToActivityDtoList(ActivitiesData.ACTIVITIES, zone);

        if (groupBy.isEmpty()) {
            return activities;
        }

        List<ActivityDto> result = new ArrayList<>();
        groupActivities(activities, groupBy, 0, result);
        return result;
    }

    private void groupActivities(List<ActivityDto> activities, List<GroupField> groupBy, int level, List<ActivityDto> result) {
        if (level == groupBy.size()) {
            result.add(sumActivities(activities, groupBy));
            return;
        }

        GroupField field = groupBy.get(level);
        activities.stream()
                .collect(Collectors.groupingBy(activity -> valueOf(activity, field), LinkedHashMap::new, Collectors.toList()))
                .values()
                .forEach(group -> groupActivities(group, groupBy, level + 1, result));
    }

    private ActivityDto sumActivities(List<ActivityDto> activities, List<GroupField> groupBy) {
        ActivityDto first = activities.get(0);
        return ActivityDto.builder()
                .project(groupBy.contains(GroupField.PROJECT) ? first.getProject() : null)
                .employee(groupBy.contains(GroupField.EMPLOYEE) ? first.getEmployee() : null)
                .date(groupBy.contains(GroupField.DATE) ? first.getDate() : null)
                .hours(activities.stream().mapToInt(ActivityDto::getHours).sum())
                .build();
    }

    private Object valueOf(ActivityDto activity, GroupField field) {
        return switch (field) {
            case PROJECT -> activity.getProject();
            case EMPLOYEE -> activity.getEmployee();
            case DATE -> activity.getDate();
        };
    }
}
