package com.olympic.management.mapper;

import com.olympic.management.dto.ResultResponse;
import com.olympic.management.entity.Result;

public class ResultMapper {

    public static ResultResponse toResponse(Result result) {

        return ResultResponse.builder()
                .id(result.getId())
                .rank(result.getRank())
                .performance(result.getPerformance())
                .medal(result.getMedal())
                .athlete(result.getAthlete().getFirstName() + " " + result.getAthlete().getLastName())
                .event(result.getEvent().getName())
                .build();
    }
}