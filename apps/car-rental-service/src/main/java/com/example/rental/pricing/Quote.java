package com.example.rental.pricing;

import java.math.BigDecimal;

import com.fasterxml.jackson.annotation.JsonProperty;

// reponse de POST /quotes ; Python ecrit daily_rate en snake_case
public record Quote(
        String category,
        int days,
        @JsonProperty("daily_rate") BigDecimal dailyRate,
        BigDecimal total,
        String currency) {
}
