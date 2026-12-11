package com.lohith.weatherforecasting.dtos;

import lombok.Getter;
import lombok.Setter;

import java.util.List;
@Getter
@Setter

public class DailyWeatherDTO {
    private List<String> time;
    private List<Double> temperature_2m_max;
    private List<Double> temperature_2m_min;
    private List<Double> precipitation_probability_max;
}
