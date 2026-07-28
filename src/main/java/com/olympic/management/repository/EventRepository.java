package com.olympic.management.repository;

import com.olympic.management.entity.Event;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;

public interface EventRepository extends JpaRepository<Event, Long> {

    List<Event> findByEventDate(LocalDate eventDate);

    List<Event> findByDiscipline_NameContainingIgnoreCase(String discipline);

}