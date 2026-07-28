package com.olympic.management.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class CountryResponse {

    private Long id;
    private String name;
    private String code;
    private String continent;
}