package com.olympic.management.service.impl;

import com.olympic.management.dto.AthleteRequest;
import com.olympic.management.dto.AthleteResponse;
import com.olympic.management.entity.Athlete;
import com.olympic.management.entity.Country;
import com.olympic.management.entity.Discipline;
import com.olympic.management.mapper.AthleteMapper;
import com.olympic.management.repository.AthleteRepository;
import com.olympic.management.repository.CountryRepository;
import com.olympic.management.repository.DisciplineRepository;
import com.olympic.management.service.AthleteService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import com.olympic.management.exception.ResourceNotFoundException;
import com.olympic.management.enums.Gender;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AthleteServiceImpl implements AthleteService {

    private final AthleteRepository athleteRepository;
    private final CountryRepository countryRepository;
    private final DisciplineRepository disciplineRepository;

    @Override
    public AthleteResponse create(AthleteRequest request) {

        Country country = countryRepository.findById(request.getCountryId())
                .orElseThrow(() -> new ResourceNotFoundException("Country introuvable"));

        Discipline discipline = disciplineRepository.findById(request.getDisciplineId())
                .orElseThrow(() -> new ResourceNotFoundException("Discipline introuvable"));

        Athlete athlete = Athlete.builder()
                .firstName(request.getFirstName())
                .lastName(request.getLastName())
                .gender(request.getGender())
                .dateOfBirth(request.getDateOfBirth())
                .height(request.getHeight())
                .weight(request.getWeight())
                .country(country)
                .discipline(discipline)
                .build();

        Athlete saved = athleteRepository.save(athlete);

        return AthleteMapper.toResponse(saved);
    }

    @Override
    public List<AthleteResponse> findAll() {
        return athleteRepository.findAll()
                .stream()
                .map(AthleteMapper::toResponse)
                .toList();
    }

    @Override
    public AthleteResponse findById(Long id) {

        Athlete athlete = athleteRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Athlete introuvable"));

        return AthleteMapper.toResponse(athlete);
    }

    @Override
    public AthleteResponse update(Long id, AthleteRequest request) {

        Athlete athlete = athleteRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Athlete introuvable"));

        Country country = countryRepository.findById(request.getCountryId())
                .orElseThrow(() -> new ResourceNotFoundException("Country introuvable"));

        Discipline discipline = disciplineRepository.findById(request.getDisciplineId())
                .orElseThrow(() -> new ResourceNotFoundException("Discipline introuvable"));

        athlete.setFirstName(request.getFirstName());
        athlete.setLastName(request.getLastName());
        athlete.setGender(request.getGender());
        athlete.setDateOfBirth(request.getDateOfBirth());
        athlete.setHeight(request.getHeight());
        athlete.setWeight(request.getWeight());
        athlete.setCountry(country);
        athlete.setDiscipline(discipline);

        Athlete updated = athleteRepository.save(athlete);

        return AthleteMapper.toResponse(updated);
    }

    @Override
    public void delete(Long id) {

        Athlete athlete = athleteRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Athlete introuvable"));

        athleteRepository.delete(athlete);
    }
    @Override
    public List<AthleteResponse> searchByFirstName(String firstName) {

        return athleteRepository.findByFirstNameContainingIgnoreCase(firstName)
                .stream()
                .map(AthleteMapper::toResponse)
                .toList();
    }

    @Override
    public List<AthleteResponse> searchByLastName(String lastName) {

        return athleteRepository.findByLastNameContainingIgnoreCase(lastName)
                .stream()
                .map(AthleteMapper::toResponse)
                .toList();
    }

    @Override
    public List<AthleteResponse> searchByGender(Gender gender) {

        return athleteRepository.findByGender(gender)
                .stream()
                .map(AthleteMapper::toResponse)
                .toList();
    }

    @Override
    public List<AthleteResponse> searchByCountry(String country) {

        return athleteRepository.findByCountry_NameContainingIgnoreCase(country)
                .stream()
                .map(AthleteMapper::toResponse)
                .toList();
    }

    @Override
    public List<AthleteResponse> searchByDiscipline(String discipline) {

        return athleteRepository.findByDiscipline_NameContainingIgnoreCase(discipline)
                .stream()
                .map(AthleteMapper::toResponse)
                .toList();
    }
}