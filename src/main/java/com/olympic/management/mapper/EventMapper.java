package com.olympic.management.mapper;

import com.olympic.management.dto.EventResponse;
import com.olympic.management.entity.Event;

public class EventMapper {

    public static EventResponse toResponse(Event event) {

        return EventResponse.builder()
                .id(event.getId())
                .name(event.getName())
                .eventDate(event.getEventDate())
                .location(event.getLocation())
                .status(event.getStatus())
                .discipline(event.getDiscipline().getName())
                .build();

    }

}