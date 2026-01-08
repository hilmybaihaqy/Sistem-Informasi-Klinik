package com.clinic.system.repository;

import com.clinic.system.model.RekamMedis;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface RekamMedisRepository extends JpaRepository<RekamMedis, Long> {
    Optional<RekamMedis> findByAppointmentId(Long appointmentId);
}
