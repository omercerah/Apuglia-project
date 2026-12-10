package com.apuliasoft.aggregazioni.controllers;

import com.apuliasoft.aggregazioni.dto.ActivityDto;
import com.apuliasoft.aggregazioni.dto.GroupField;
import com.apuliasoft.aggregazioni.services.activities.ActivitiesService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/activities")
@RequiredArgsConstructor
public class ActivitiesController {

    private final ActivitiesService activitiesService;

    @GetMapping
    public ResponseEntity<List<ActivityDto>> getActivities(@RequestParam(required = false) List<String> groupBy) {
        List<GroupField> fields = groupBy == null ? List.of() : groupBy.stream()
                .filter(key -> !key.isBlank())
                .map(GroupField::fromKey)
                .distinct()
                .toList();
        return ResponseEntity.ok(activitiesService.getActivities(fields));
    }
}
