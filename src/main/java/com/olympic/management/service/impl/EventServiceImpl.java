package com.olympic.management.service.impl;

import com.olympic.management.dto.EventRequest;
import com.olympic.management.dto.EventResponse;
import com.olympic.management.entity.Discipline;
import com.olympic.management.entity.Event;
import com.olympic.management.exception.ResourceNotFoundException;
import com.olympic.management.mapper.EventMapper;
import com.olympic.management.repository.DisciplineRepository;
import com.olympic.management.repository.EventRepository;
import com.olympic.management.service.EventService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class EventServiceImpl implements EventService {

    private final EventRepository eventRepository;
    private final DisciplineRepository disciplineRepository;

    @Override
    public EventResponse create(EventRequest request) {

        Discipline discipline = disciplineRepository.findById(request.getDisciplineId())
                .orElseThrow(() -> new ResourceNotFoundException("Discipline introuvable"));

        Event event = Event.builder()
                .name(request.getName())
                .eventDate(request.getEventDate())
                .location(request.getLocation())
                .status(request.getStatus())
                .discipline(discipline)
                .build();

        return EventMapper.toResponse(eventRepository.save(event));
    }

    @Override
    public List<EventResponse> findAll() {
        return eventRepository.findAll()
                .stream()
                .map(EventMapper::toResponse)
                .toList();
    }

    @Override
    public EventResponse findById(Long id) {
        Event event = eventRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Épreuve introuvable"));

        return EventMapper.toResponse(event);
    }

    @Override
    public EventResponse update(Long id, EventRequest request) {

        Event event = eventRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Épreuve introuvable"));

        Discipline discipline = disciplineRepository.findById(request.getDisciplineId())
                .orElseThrow(() -> new ResourceNotFoundException("Discipline introuvable"));

        event.setName(request.getName());
        event.setEventDate(request.getEventDate());
        event.setLocation(request.getLocation());
        event.setStatus(request.getStatus());
        event.setDiscipline(discipline);

        return EventMapper.toResponse(eventRepository.save(event));
    }

    @Override
    public void delete(Long id) {
        Event event = eventRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Épreuve introuvable"));

        eventRepository.delete(event);
    }

    @Override
    public List<EventResponse> searchByDate(LocalDate date) {
        return eventRepository.findByEventDate(date)
                .stream()
                .map(EventMapper::toResponse)
                .toList();
    }

    @Override
    public List<EventResponse> searchByDiscipline(String discipline) {
        return eventRepository.findByDiscipline_NameContainingIgnoreCase(discipline)
                .stream()
                .map(EventMapper::toResponse)
                .toList();
    }
}