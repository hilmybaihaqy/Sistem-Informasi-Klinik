package com.clinic.system.service;

import com.clinic.system.model.TandaVital;
import java.util.List;
import java.util.Optional;

public interface TandaVitalService {
    TandaVital save(TandaVital tandaVital);

    Optional<TandaVital> findByAppointmentId(Long appointmentId);

    List<TandaVital> findAll();
}
