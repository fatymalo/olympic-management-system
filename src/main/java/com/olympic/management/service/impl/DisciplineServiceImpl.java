package com.olympic.management.service.impl;

import com.olympic.management.dto.DisciplineRequest;
import com.olympic.management.dto.DisciplineResponse;
import com.olympic.management.entity.Discipline;
import com.olympic.management.mapper.DisciplineMapper;
import com.olympic.management.repository.DisciplineRepository;
import com.olympic.management.service.DisciplineService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import com.olympic.management.exception.ResourceNotFoundException;

import java.util.List;

@Service
@RequiredArgsConstructor
public class DisciplineServiceImpl implements DisciplineService {

    private final DisciplineRepository disciplineRepository;

    @Override
    public DisciplineResponse create(DisciplineRequest request) {

        Discipline discipline = DisciplineMapper.toEntity(request);

        Discipline saved = disciplineRepository.save(discipline);

        return DisciplineMapper.toResponse(saved);
    }

    @Override
    public List<DisciplineResponse> findAll() {
        return disciplineRepository.findAll()
                .stream()
                .map(DisciplineMapper::toResponse)
                .toList();
    }

    @Override
    public DisciplineResponse findById(Long id) {

        Discipline discipline = disciplineRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Pays introuvable"));

        return DisciplineMapper.toResponse(discipline);
    }

    @Override
    public DisciplineResponse update(Long id, DisciplineRequest request) {

        Discipline discipline = disciplineRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Pays introuvable"));

        discipline.setName(request.getName());
        discipline.setDescription(request.getDescription());

        Discipline updated = disciplineRepository.save(discipline);

        return DisciplineMapper.toResponse(updated);
    }

    @Override
    public void delete(Long id) {

        Discipline discipline = disciplineRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Pays introuvable"));

        disciplineRepository.delete(discipline);
    }
}