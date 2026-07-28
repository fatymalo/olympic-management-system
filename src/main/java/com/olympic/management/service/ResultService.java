package com.olympic.management.service;

import com.olympic.management.dto.ResultRequest;
import com.olympic.management.dto.ResultResponse;

import java.util.List;

public interface ResultService {

    ResultResponse create(ResultRequest request);

    List<ResultResponse> findAll();

    ResultResponse findById(Long id);

    void delete(Long id);

}