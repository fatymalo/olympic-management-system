package com.olympic.management.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class ResultRequest {

    @NotNull
    @Min(1)
    private Integer rank;

    @NotNull
    private Double performance;

    @NotNull
    private Long athleteId;

    @NotNull
    private Long eventId;
}