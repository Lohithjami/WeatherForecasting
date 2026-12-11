package com.lohith.weatherforecasting.dtos;

import java.util.List;

public class GeoCodingResponceDto {
    private List<LocationDTO> results;

    public List<LocationDTO> getResults(){
          return results;
    }
    public void setResults(List<LocationDTO> results){
        this.results = results;
    }
}
