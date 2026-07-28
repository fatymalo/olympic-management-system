package com.olympic.management.service;

import com.olympic.management.dto.DisciplineRequest;
import com.olympic.management.dto.DisciplineResponse;

import java.util.List;

public interface DisciplineService {

    DisciplineResponse create(DisciplineRequest request);

    List<DisciplineResponse> findAll();

    DisciplineResponse findById(Long id);

    DisciplineResponse update(Long id, DisciplineRequest request);

    void delete(Long id);
}