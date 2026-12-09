package com.example.rental.entity;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import com.fasterxml.jackson.databind.ObjectMapper;

@DisplayName("CarCategory Tests")
class CarCategoryTest {

    private final ObjectMapper mapper = new ObjectMapper();

    @Test
    @DisplayName("Should serialize categories with the pricing service values")
    void testJsonValues() throws Exception {
        assertEquals("\"economy\"", mapper.writeValueAsString(CarCategory.ECONOMY));
        assertEquals("\"standard\"", mapper.writeValueAsString(CarCategory.STANDARD));
        assertEquals("\"premium\"", mapper.writeValueAsString(CarCategory.PREMIUM));
    }

    @Test
    @DisplayName("Should expose the category of a car in lowercase JSON")
    void testCarJsonContainsCategory() throws Exception {
        Car car = new Car("ABC123", "Toyota", CarCategory.ECONOMY);

        String json = mapper.writeValueAsString(car);

        assertEquals(true, json.contains("\"category\":\"economy\""));
    }
}
