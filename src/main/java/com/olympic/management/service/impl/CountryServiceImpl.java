package com.olympic.management.service.impl;

import com.olympic.management.dto.CountryRequest;
import com.olympic.management.dto.CountryResponse;
import com.olympic.management.entity.Country;
import com.olympic.management.mapper.CountryMapper;
import com.olympic.management.repository.CountryRepository;
import com.olympic.management.service.CountryService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import com.olympic.management.exception.ResourceNotFoundException;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CountryServiceImpl implements CountryService {

    private final CountryRepository countryRepository;

    @Override
    public CountryResponse create(CountryRequest request) {

        Country country = CountryMapper.toEntity(request);

        Country saved = countryRepository.save(country);

        return CountryMapper.toResponse(saved);
    }

    @Override
    public List<CountryResponse> findAll() {
        return countryRepository.findAll()
                .stream()
                .map(CountryMapper::toResponse)
                .toList();
    }

    @Override
    public CountryResponse findById(Long id) {

        Country country = countryRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Pays introuvable"));

        return CountryMapper.toResponse(country);
    }

    @Override
    public CountryResponse update(Long id, CountryRequest request) {

        Country country = countryRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Pays introuvable"));

        country.setName(request.getName());
        country.setCode(request.getCode());
        country.setContinent(request.getContinent());

        Country updated = countryRepository.save(country);

        return CountryMapper.toResponse(updated);
    }

    @Override
    public void delete(Long id) {

        Country country = countryRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Pays introuvable"));

        countryRepository.delete(country);
    }
}