package com.apuliasoft.aggregazioni.services.activities;

import com.apuliasoft.aggregazioni.dto.AggregationResult;
import com.apuliasoft.aggregazioni.dto.GroupField;

import java.util.List;

public interface ActivitiesService {

    /**
     * Aggrega le attività sui campi indicati, nell'ordine indicato, sommando le ore.
     * Con lista vuota restituisce le attività senza aggregazione.
     */
    AggregationResult aggregate(List<GroupField> groupBy);
}
