package com.olympic.management.service;

import com.olympic.management.dto.EventRequest;
import com.olympic.management.dto.EventResponse;

import java.time.LocalDate;
import java.util.List;

public interface EventService {

    EventResponse create(EventRequest request);

    List<EventResponse> findAll();

    EventResponse findById(Long id);

    EventResponse update(Long id, EventRequest request);

    void delete(Long id);

    List<EventResponse> searchByDate(LocalDate date);

    List<EventResponse> searchByDiscipline(String discipline);

}