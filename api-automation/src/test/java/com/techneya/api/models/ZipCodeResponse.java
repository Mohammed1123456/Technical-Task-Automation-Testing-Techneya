package com.techneya.api.models;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;
import java.util.List;

/**
 * POJO for Zippopotam API response
 */
@Data
public class ZipCodeResponse {
    
    @JsonProperty("post code")
    private String postCode;
    
    @JsonProperty("country")
    private String country;
    
    @JsonProperty("country abbreviation")
    private String countryAbbreviation;
    
    @JsonProperty("places")
    private List<Place> places;
}

