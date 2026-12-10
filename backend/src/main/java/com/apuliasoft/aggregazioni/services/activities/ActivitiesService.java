package com.apuliasoft.aggregazioni.services.activities;

import com.apuliasoft.aggregazioni.dto.ActivityDto;
import com.apuliasoft.aggregazioni.dto.GroupField;

import java.util.List;

public interface ActivitiesService {

    List<ActivityDto> getActivities(List<GroupField> groupBy);
}
