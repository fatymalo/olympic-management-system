package com.olympic.management.mapper;

import com.olympic.management.dto.DisciplineRequest;
import com.olympic.management.dto.DisciplineResponse;
import com.olympic.management.entity.Discipline;

public class DisciplineMapper {

    public static Discipline toEntity(DisciplineRequest request) {
        return Discipline.builder()
                .name(request.getName())
                .description(request.getDescription())
                .build();
    }

    public static DisciplineResponse toResponse(Discipline discipline) {
        return DisciplineResponse.builder()
                .id(discipline.getId())
                .name(discipline.getName())
                .description(discipline.getDescription())
                .build();
    }
}