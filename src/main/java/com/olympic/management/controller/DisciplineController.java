package com.olympic.management.controller;

import com.olympic.management.dto.DisciplineRequest;
import com.olympic.management.dto.DisciplineResponse;
import com.olympic.management.service.DisciplineService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/disciplines")
@RequiredArgsConstructor
public class DisciplineController {

    private final DisciplineService disciplineService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public DisciplineResponse create(@Valid @RequestBody DisciplineRequest request) {
        return disciplineService.create(request);
    }

    @GetMapping
    public List<DisciplineResponse> findAll() {
        return disciplineService.findAll();
    }

    @GetMapping("/{id}")
    public DisciplineResponse findById(@PathVariable Long id) {
        return disciplineService.findById(id);
    }

    @PutMapping("/{id}")
    public DisciplineResponse update(@PathVariable Long id,
                                     @Valid @RequestBody DisciplineRequest request) {
        return disciplineService.update(id, request);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        disciplineService.delete(id);
    }
}