package com.olympic.management.service.impl;

import com.olympic.management.dto.ResultRequest;
import com.olympic.management.dto.ResultResponse;
import com.olympic.management.entity.Athlete;
import com.olympic.management.entity.Event;
import com.olympic.management.entity.Result;
import com.olympic.management.enums.MedalType;
import com.olympic.management.exception.ResourceNotFoundException;
import com.olympic.management.mapper.ResultMapper;
import com.olympic.management.repository.AthleteRepository;
import com.olympic.management.repository.EventRepository;
import com.olympic.management.repository.ResultRepository;
import com.olympic.management.service.ResultService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ResultServiceImpl implements ResultService {

    private final ResultRepository resultRepository;
    private final AthleteRepository athleteRepository;
    private final EventRepository eventRepository;

    @Override
    public ResultResponse create(ResultRequest request) {

        Athlete athlete = athleteRepository.findById(request.getAthleteId())
                .orElseThrow(() -> new ResourceNotFoundException("Athlète introuvable"));

        Event event = eventRepository.findById(request.getEventId())
                .orElseThrow(() -> new ResourceNotFoundException("Épreuve introuvable"));

        MedalType medal;

        switch (request.getRank()) {
            case 1 -> medal = MedalType.GOLD;
            case 2 -> medal = MedalType.SILVER;
            case 3 -> medal = MedalType.BRONZE;
            default -> medal = MedalType.NONE;
        }

        Result result = Result.builder()
                .rank(request.getRank())
                .performance(request.getPerformance())
                .medal(medal)
                .athlete(athlete)
                .event(event)
                .build();

        return ResultMapper.toResponse(resultRepository.save(result));
    }

    @Override
    public List<ResultResponse> findAll() {
        return resultRepository.findAll()
                .stream()
                .map(ResultMapper::toResponse)
                .toList();
    }

    @Override
    public ResultResponse findById(Long id) {
        Result result = resultRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Résultat introuvable"));

        return ResultMapper.toResponse(result);
    }

    @Override
    public void delete(Long id) {
        Result result = resultRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Résultat introuvable"));

        resultRepository.delete(result);
    }
}