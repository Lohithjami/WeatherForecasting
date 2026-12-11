package com.lohith.weatherforecasting.clients;


import com.lohith.weatherforecasting.dtos.GeoCodingResponceDto;
import com.lohith.weatherforecasting.dtos.WeatherResponceDTO;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;
import org.springframework.web.util.UriComponentsBuilder;


@Component
public class OpenMeteClient {

    private final RestClient restClient;

    public OpenMeteClient(RestClient restClient) {
        this.restClient = restClient;
    }

    public WeatherResponceDTO getWeather(double latitude, double longitude) {
        String url = UriComponentsBuilder
                .fromUriString("https://api.open-meteo.com/v1/forecast")
                .queryParam("latitude", latitude)
                .queryParam("longitude", longitude)
                .queryParam("current", "temperature_2m,relative_humidity_2m,apparent_temperature,is_day,precipitation,weather_code,wind_speed_10m")
                .queryParam("daily", "temperature_2m_max,temperature_2m_min,precipitation_probability_max")
                .toUriString();

        return restClient.get()
                .uri(url)
                .retrieve()
                .body(WeatherResponceDTO.class);
    }
    public GeoCodingResponceDto searchCity(String cityName) {
        String url = UriComponentsBuilder
                .fromUriString("https://geocoding-api.open-meteo.com/v1/search")
                .queryParam("name", cityName)
                .queryParam("count", 1)
                .toUriString();

        return restClient.get()
                .uri(url)
                .retrieve()
                .body(GeoCodingResponceDto.class);
    }
}
