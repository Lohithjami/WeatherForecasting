package com.lohith.weatherforecasting.services;

import com.lohith.weatherforecasting.dtos.WeatherResponceDTO;

public interface WeatherService {

    WeatherResponceDTO getWeather(double latitude, double longitude);
    WeatherResponceDTO getWeatherByCity(String city);
}
