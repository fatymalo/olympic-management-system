package com.olympic.management.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
@AllArgsConstructor
public class MedalTableResponse {

    private String country;

    private long gold;

    private long silver;

    private long bronze;

    private long total;
}