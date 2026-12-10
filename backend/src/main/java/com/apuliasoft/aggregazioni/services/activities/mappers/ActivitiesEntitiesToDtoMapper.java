package com.apuliasoft.aggregazioni.services.activities.mappers;

import com.apuliasoft.aggregazioni.dto.ActivityDto;
import com.apuliasoft.aggregazioni.dto.EmployeeDto;
import com.apuliasoft.aggregazioni.dto.ProjectDto;
import com.apuliasoft.aggregazioni.entities.ActivityEntity;
import com.apuliasoft.aggregazioni.entities.EmployeeEntity;
import com.apuliasoft.aggregazioni.entities.ProjectEntity;

import java.time.ZoneId;
import java.util.List;

public class ActivitiesEntitiesToDtoMapper {

    public List<ActivityDto> activityEntityListToActivityDtoList(List<ActivityEntity> activityEntityList, ZoneId zone) {
        return activityEntityList.stream()
                .map(activityEntity -> activityEntityToActivityDto(activityEntity, zone))
                .toList();
    }

    public ActivityDto activityEntityToActivityDto(ActivityEntity activityEntity, ZoneId zone) {
        return ActivityDto.builder()
                .project(projectEntityToProjectDto(activityEntity.getProject()))
                .employee(employeeEntityToEmployeeDto(activityEntity.getEmployee()))
                .date(activityEntity.getDate().atZone(zone).toLocalDate())
                .hours(activityEntity.getHours())
                .build();
    }

    public ProjectDto projectEntityToProjectDto(ProjectEntity projectEntity) {
        return ProjectDto.builder()
                .id(projectEntity.getId())
                .name(projectEntity.getName())
                .build();
    }

    public EmployeeDto employeeEntityToEmployeeDto(EmployeeEntity employeeEntity) {
        return EmployeeDto.builder()
                .id(employeeEntity.getId())
                .name(employeeEntity.getName())
                .build();
    }
}
