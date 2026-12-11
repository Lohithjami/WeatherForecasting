package com.lohith.weatherforecasting.services;

import com.lohith.weatherforecasting.clients.OpenMeteClient;
import com.lohith.weatherforecasting.dtos.GeoCodingResponceDto;
import com.lohith.weatherforecasting.dtos.LocationDTO;
import com.lohith.weatherforecasting.dtos.WeatherResponceDTO;
import org.springframework.stereotype.Service;

@Service
public class WeatherServiceImpl implements WeatherService {

    private final OpenMeteClient openMeteoClient;

    public WeatherServiceImpl(OpenMeteClient openMeteoClient) {
        this.openMeteoClient = openMeteoClient;
    }

    @Override
    public WeatherResponceDTO getWeather(double latitude, double longitude) {
        return openMeteoClient.getWeather(latitude, longitude);
    }

    @Override
    public WeatherResponceDTO getWeatherByCity(String city) {
        GeoCodingResponceDto geoResponse = openMeteoClient.searchCity(city);
        if (geoResponse == null || geoResponse.getResults() == null || geoResponse.getResults().isEmpty()) {
            throw new RuntimeException("City not found: " + city);
        }
        LocationDTO location = geoResponse.getResults().get(0);
        return openMeteoClient.getWeather(location.getLatitude(), location.getLongitude());
    }
}
