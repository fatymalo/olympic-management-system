package com.olympic.management.mapper;

import com.olympic.management.dto.AthleteResponse;
import com.olympic.management.entity.Athlete;

public class AthleteMapper {

    public static AthleteResponse toResponse(Athlete athlete) {

        return AthleteResponse.builder()
                .id(athlete.getId())
                .firstName(athlete.getFirstName())
                .lastName(athlete.getLastName())
                .gender(athlete.getGender())
                .dateOfBirth(athlete.getDateOfBirth())
                .height(athlete.getHeight())
                .weight(athlete.getWeight())
                .country(athlete.getCountry().getName())
                .discipline(athlete.getDiscipline().getName())
                .build();
    }
}