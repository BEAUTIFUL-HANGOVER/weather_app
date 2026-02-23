package com.example.weather_app.dto;

import java.time.LocalDate;

public record WeatherCreateRequest(
        String city,
        String title,
        LocalDate todayDate,
        String todayTelop,
        String tomorrowTelop,
        String description
) {}