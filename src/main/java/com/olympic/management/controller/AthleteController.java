package com.olympic.management.controller;

import com.olympic.management.dto.AthleteRequest;
import com.olympic.management.dto.AthleteResponse;
import com.olympic.management.service.AthleteService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import com.olympic.management.enums.Gender;

import java.util.List;

@RestController
@RequestMapping("/api/athletes")
@RequiredArgsConstructor
public class AthleteController {

    private final AthleteService athleteService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public AthleteResponse create(@Valid @RequestBody AthleteRequest request) {
        return athleteService.create(request);
    }

    @GetMapping
    public List<AthleteResponse> findAll() {
        return athleteService.findAll();
    }

    @GetMapping("/{id}")
    public AthleteResponse findById(@PathVariable Long id) {
        return athleteService.findById(id);
    }

    @PutMapping("/{id}")
    public AthleteResponse update(@PathVariable Long id,
                                  @Valid @RequestBody AthleteRequest request) {
        return athleteService.update(id, request);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        athleteService.delete(id);
    }
    @GetMapping("/search/firstname")
    public List<AthleteResponse> searchByFirstName(@RequestParam String value) {
        return athleteService.searchByFirstName(value);
    }

    @GetMapping("/search/lastname")
    public List<AthleteResponse> searchByLastName(@RequestParam String value) {
        return athleteService.searchByLastName(value);
    }

    @GetMapping("/search/gender")
    public List<AthleteResponse> searchByGender(@RequestParam Gender value) {
        return athleteService.searchByGender(value);
    }

    @GetMapping("/search/country")
    public List<AthleteResponse> searchByCountry(@RequestParam String value) {
        return athleteService.searchByCountry(value);
    }

    @GetMapping("/search/discipline")
    public List<AthleteResponse> searchByDiscipline(@RequestParam String value) {
        return athleteService.searchByDiscipline(value);
    }
}