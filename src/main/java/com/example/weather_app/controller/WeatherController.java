package com.example.weather_app.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.ModelAndView;
import tools.jackson.databind.JsonNode;
import tools.jackson.databind.ObjectMapper;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.HashMap;

@RestController
@Controller
public class WeatherController {
    @GetMapping
    public ModelAndView home() {
        ModelAndView mav = new ModelAndView();
        mav.setViewName("/home");
        return mav;
    }

    @PostMapping("/getWeatherInfo")
    public HashMap<String, String> getWeatherInfo(@RequestBody String city) {
        ObjectMapper mapper = new ObjectMapper();
        HashMap<String, String> weatherInfo = new HashMap<>();

        try {
            HashMap<String, String> param = new HashMap<>();
            param = mapper.readValue(city, HashMap.class);

            System.out.println("cityCode");
            System.out.println(param.get("code"));

            HttpClient client = HttpClient.newHttpClient();
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create("https://weather.tsukumijima.net/api/forecast?city=" + param.get("code")))
                    .GET()
                    .build();

            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
            JsonNode root = mapper.readTree(response.body());
            weatherInfo.put("title", root.get("title").asString());
            weatherInfo.put("todayDate", root.get("forecasts").get(0).get("date").asString());
            weatherInfo.put("today", root.get("forecasts").get(0).get("dateLabel").asString());
            weatherInfo.put("todayTelop", root.get("forecasts").get(0).get("telop").asString());
            weatherInfo.put("tomorrow", root.get("forecasts").get(1).get("dateLabel").asString());
            weatherInfo.put("tomorrowTelop", root.get("forecasts").get(1).get("telop").asString());
            weatherInfo.put("description", root.get("description").get("bodyText").asString());
        } catch(Exception e) {
            e.printStackTrace();
        }
        return weatherInfo;
    }
}
