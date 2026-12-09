package com.example.rental.entity;

import com.fasterxml.jackson.annotation.JsonValue;

public enum CarCategory {
    ECONOMY("economy"),
    STANDARD("standard"),
    PREMIUM("premium");

    private final String apiValue;

    CarCategory(String apiValue) {
        this.apiValue = apiValue;
    }

    // valeur attendue par le service de tarification (contrat POST /quotes)
    @JsonValue
    public String getApiValue() {
        return apiValue;
    }
}
