package com.olympic.management.dto;

import com.olympic.management.enums.MedalType;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class ResultResponse {

    private Long id;

    private Integer rank;

    private Double performance;

    private MedalType medal;

    private String athlete;

    private String event;
}