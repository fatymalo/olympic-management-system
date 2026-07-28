package com.olympic.management.dto;

import com.olympic.management.enums.EventStatus;
import lombok.Builder;
import lombok.Data;

import java.time.LocalDate;

@Data
@Builder
public class EventResponse {

    private Long id;

    private String name;

    private LocalDate eventDate;

    private String location;

    private EventStatus status;

    private String discipline;

}