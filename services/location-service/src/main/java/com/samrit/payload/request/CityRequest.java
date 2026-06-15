package com.samrit.payload.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class CityRequest {
    @NotBlank(message = "City name is required")
    @Size(max = 10)
    private  String name;

    @NotBlank(message = "City code is required")
    @Size(max = 10)
    private  String cityCode;
    @NotBlank(message = "Country code is required")
    @Size(max = 10)
    private  String countryCode;

    @NotBlank(message = "City name is required")
    @Size(max = 100)
    private  String countryName;

    @Size(max = 10)
    private  String regionCode;
    @Size(max = 10)
    private  String timeZoneOffset;
}
