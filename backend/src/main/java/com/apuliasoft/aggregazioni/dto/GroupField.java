package com.apuliasoft.aggregazioni.dto;

import java.util.Arrays;

/**
 * Campi su cui è possibile aggregare le attività.
 */
public enum GroupField {

    PROJECT("project"),
    EMPLOYEE("employee"),
    DATE("date");

    private final String key;

    GroupField(String key) {
        this.key = key;
    }

    public String getKey() {
        return key;
    }

    public static GroupField fromKey(String key) {
        return Arrays.stream(values())
                .filter(field -> field.key.equalsIgnoreCase(key.trim()))
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("Campo di aggregazione non valido: " + key));
    }
}
