package com.olympic.management.service;

import com.olympic.management.dto.AthleteRequest;
import com.olympic.management.dto.AthleteResponse;
import com.olympic.management.enums.Gender;

import java.util.List;

public interface AthleteService {

    AthleteResponse create(AthleteRequest request);

    List<AthleteResponse> findAll();

    AthleteResponse findById(Long id);

    AthleteResponse update(Long id, AthleteRequest request);

    void delete(Long id);


    List<AthleteResponse> searchByFirstName(String firstName);

    List<AthleteResponse> searchByLastName(String lastName);

    List<AthleteResponse> searchByGender(Gender gender);

    List<AthleteResponse> searchByCountry(String country);

    List<AthleteResponse> searchByDiscipline(String discipline);
}