package com.lohith.weatherforecasting.dtos;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class currentweatherDTO {

    private String time;
    private Double temperature_2m;
    private Integer relative_humidity_2m;
    private Double apparent_temperature;
    private Integer is_day;
    private Double precipitation;
    private Integer weather_code;
    private Double wind_speed_10m;
}
