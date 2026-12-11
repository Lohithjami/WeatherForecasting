package com.lohith.weatherforecasting.dtos;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter

public class LocationDTO {
    private String name;
    private Double latitude;
    private Double longitude;
    private String country;
    private String admin1;
    private String timezone;

}
