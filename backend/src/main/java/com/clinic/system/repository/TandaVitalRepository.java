package com.clinic.system.repository;

import com.clinic.system.model.TandaVital;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface TandaVitalRepository extends JpaRepository<TandaVital, Long> {
    Optional<TandaVital> findByAppointmentId(Long appointmentId);
}
