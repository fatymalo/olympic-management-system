package com.olympic.management.mapper;

import com.olympic.management.dto.CountryRequest;
import com.olympic.management.dto.CountryResponse;
import com.olympic.management.entity.Country;

public class CountryMapper {

    public static Country toEntity(CountryRequest request) {
        return Country.builder()
                .name(request.getName())
                .code(request.getCode())
                .continent(request.getContinent())
                .build();
    }

    public static CountryResponse toResponse(Country country) {
        return CountryResponse.builder()
                .id(country.getId())
                .name(country.getName())
                .code(country.getCode())
                .continent(country.getContinent())
                .build();
    }
}