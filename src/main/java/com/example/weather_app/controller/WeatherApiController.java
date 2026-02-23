package com.example.weather_app.controller;

import com.example.weather_app.dto.WeatherCreateRequest;
import com.example.weather_app.dto.WeatherResponse;
import com.example.weather_app.service.WeatherService;
import org.springframework.web.bind.annotation.*;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.HashMap;
import java.util.List;

@RestController
@RequestMapping("/api/weather")
public class WeatherApiController {

    private final WeatherService service;

    public WeatherApiController (WeatherService service) {
        this.service = service;
    }

    @PostMapping("/getInfo")
    public HashMap<String, String> getWeatherInfo (@RequestBody CityRequest city) {
        ObjectMapper mapper = new ObjectMapper();
        HashMap<String, String> weatherInfo = new HashMap<>();
        try {
            HttpClient client = HttpClient.newHttpClient();
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create("https://weather.tsukumijima.net/api/forecast?city=" + city.getCode()))
                    .GET()
                    .build();

            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
            JsonNode root = mapper.readTree(response.body());

            weatherInfo.put("title", root.get("title").asText());
            weatherInfo.put("todayDate", root.get("forecasts").get(0).get("date").asText());
            weatherInfo.put("today", root.get("forecasts").get(0).get("dateLabel").asText());
            weatherInfo.put("todayTelop", root.get("forecasts").get(0).get("telop").asText());
            weatherInfo.put("tomorrow", root.get("forecasts").get(1).get("dateLabel").asText());
            weatherInfo.put("tomorrowTelop", root.get("forecasts").get(1).get("telop").asText());
            weatherInfo.put("description", root.get("description").get("bodyText").asText());
        } catch(Exception e) {
            e.printStackTrace();
        }
        return weatherInfo;
    }

    @PostMapping("/insert")
    public void insetWeatherInfo (@RequestBody WeatherCreateRequest info) {
        service.insertWeatherLog(info);
    }

    @PostMapping("/selectLogs")
    public List<WeatherResponse> selectWeatherLogs (@RequestBody CityRequest city) {
        return service.selectWeatherLog(city);
    }

    @DeleteMapping("/deleteWeatherLog/{id}")
    public void deleteWeatherLog (@PathVariable Long id) {
        service.deleteWeatherLog(id);

    }
}
