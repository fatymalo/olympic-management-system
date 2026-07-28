package com.olympic.management.repository;

import com.olympic.management.entity.Result;
import com.olympic.management.enums.MedalType;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ResultRepository extends JpaRepository<Result, Long> {

    long countByAthlete_Country_IdAndMedal(Long countryId, MedalType medal);

    long countByMedal(MedalType medal);
}
