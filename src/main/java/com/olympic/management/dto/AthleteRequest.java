package com.olympic.management.dto;

import com.olympic.management.enums.Gender;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;

import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AthleteRequest {

    @NotBlank
    private String firstName;

    @NotBlank
    private String lastName;

    @NotNull
    private Gender gender;

    private LocalDate dateOfBirth;

    private Double height;

    private Double weight;

    @NotNull
    private Long countryId;

    @NotNull
    private Long disciplineId;
}