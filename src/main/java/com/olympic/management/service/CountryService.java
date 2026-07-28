package com.olympic.management.service;

import com.olympic.management.dto.CountryRequest;
import com.olympic.management.dto.CountryResponse;

import java.util.List;

public interface CountryService {

    CountryResponse create(CountryRequest request);

    List<CountryResponse> findAll();

    CountryResponse findById(Long id);

    CountryResponse update(Long id, CountryRequest request);

    void delete(Long id);

}