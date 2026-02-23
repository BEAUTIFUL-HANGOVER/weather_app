package com.example.weather_app.service;

import com.example.weather_app.controller.CityRequest;
import com.example.weather_app.dto.WeatherCreateRequest;
import com.example.weather_app.dto.WeatherResponse;
import com.example.weather_app.repository.WeatherRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
public class WeatherService {
    private final WeatherRepository repository;

    public WeatherService (WeatherRepository repository) { this.repository = repository; }

    @Transactional
    public int insertWeatherLog (WeatherCreateRequest log) {
        return repository.insertWeatherLog(
                log.city(), log.title(), log.todayDate(), log.todayTelop(),
                log.tomorrowTelop(), log.description()
        );
    }

    @Transactional
    public List<WeatherResponse> selectWeatherLog (CityRequest city) {
        return repository.selectWeatherLog(city.getCode());
    }

    @Transactional
    public void deleteWeatherLog (Long id) {
        repository.deleteWeatherLog(id);
    }
}
