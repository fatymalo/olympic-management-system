package com.olympic.management.controller;

import com.olympic.management.dto.ResultRequest;
import com.olympic.management.dto.ResultResponse;
import com.olympic.management.service.ResultService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/results")
@RequiredArgsConstructor
public class ResultController {

    private final ResultService resultService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ResultResponse create(@Valid @RequestBody ResultRequest request) {
        return resultService.create(request);
    }

    @GetMapping
    public List<ResultResponse> findAll() {
        return resultService.findAll();
    }

    @GetMapping("/{id}")
    public ResultResponse findById(@PathVariable Long id) {
        return resultService.findById(id);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        resultService.delete(id);
    }
}