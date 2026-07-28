package com.olympic.management.repository;

import com.olympic.management.entity.Athlete;
import com.olympic.management.enums.Gender;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface AthleteRepository extends JpaRepository<Athlete, Long> {

    List<Athlete> findByFirstNameContainingIgnoreCase(String firstName);

    List<Athlete> findByLastNameContainingIgnoreCase(String lastName);

    List<Athlete> findByGender(Gender gender);

    List<Athlete> findByCountry_NameContainingIgnoreCase(String country);

    List<Athlete> findByDiscipline_NameContainingIgnoreCase(String discipline);
}