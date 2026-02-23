package com.example.weather_app.dto;

import java.time.LocalDate;
import java.time.OffsetDateTime;

public record WeatherResponse(
        Long id,
        String city,
        String title,
        LocalDate todayDate,
        String todayTelop,
        String tomorrowTelop,
        String description,
        OffsetDateTime createdAt
) {}
