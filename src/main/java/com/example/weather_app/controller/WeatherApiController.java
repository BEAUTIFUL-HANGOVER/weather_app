package com.example.weather_app.controller;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.example.weather_app.controller.CityRequest;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.HashMap;

@RestController
public class WeatherApiController {

    @PostMapping("/getWeatherInfo")
    public HashMap<String, String> getWeatherInfo(@RequestBody CityRequest city) {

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
}
