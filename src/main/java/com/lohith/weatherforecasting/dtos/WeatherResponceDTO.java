package com.lohith.weatherforecasting.dtos;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter

public class WeatherResponceDTO {
    private Double latitude;
    private Double longitude;
    private String timezone;

    private currentweatherDTO current;
    private DailyWeatherDTO daily;
}
