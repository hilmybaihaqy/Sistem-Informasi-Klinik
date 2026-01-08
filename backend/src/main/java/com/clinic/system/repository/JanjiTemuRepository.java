package com.clinic.system.repository;

import com.clinic.system.model.JanjiTemu;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface JanjiTemuRepository extends JpaRepository<JanjiTemu, Long> {
    List<JanjiTemu> findByAppointmentDate(LocalDate date);

    List<JanjiTemu> findByAppointmentDateAndStatus(LocalDate date, JanjiTemu.AppointmentStatus status);
}
