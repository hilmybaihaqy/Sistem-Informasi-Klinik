package com.clinic.system.service;

import com.clinic.system.model.RekamMedis;
import java.util.List;
import java.util.Optional;

public interface RekamMedisService {
    RekamMedis save(RekamMedis rekamMedis);

    Optional<RekamMedis> findByAppointmentId(Long appointmentId);

    List<RekamMedis> findAll();
}
