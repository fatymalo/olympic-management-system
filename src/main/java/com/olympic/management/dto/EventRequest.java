package com.olympic.management.dto;

import com.olympic.management.enums.EventStatus;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.time.LocalDate;

@Data
public class EventRequest {

    @NotBlank
    private String name;

    @NotNull
    private LocalDate eventDate;

    @NotBlank
    private String location;

    @NotNull
    private EventStatus status;

    @NotNull
    private Long disciplineId;

}