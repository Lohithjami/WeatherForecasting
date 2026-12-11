package com.lohith.weatherforecasting.controllers;

import com.lohith.weatherforecasting.dtos.WeatherResponceDTO;
import com.lohith.weatherforecasting.services.WeatherService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;


@RestController

public class WeatherController {
    private final WeatherService weatherService;

    public WeatherController(WeatherService weatherService) {
        this.weatherService = weatherService;
    }
    @GetMapping("/weather")
    public WeatherResponceDTO getWeather(
            @RequestParam double latitude,
            @RequestParam double longitude) {

        return weatherService.getWeather(latitude, longitude);
    }
    @GetMapping("/weather/city")
    public WeatherResponceDTO getWeatherByCity(@RequestParam String name) {
        return weatherService.getWeatherByCity(name);
    }
}
