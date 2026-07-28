package com.olympic.management.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CountryRankingResponse {

    private int rank;

    private String country;

    private long gold;

    private long silver;

    private long bronze;

    private long total;

    private long points;
}