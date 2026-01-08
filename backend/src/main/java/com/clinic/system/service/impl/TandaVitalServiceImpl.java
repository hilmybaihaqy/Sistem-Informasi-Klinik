package com.clinic.system.service.impl;

import com.clinic.system.model.TandaVital;
import com.clinic.system.repository.TandaVitalRepository;
import com.clinic.system.service.TandaVitalService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class TandaVitalServiceImpl implements TandaVitalService {

    private final TandaVitalRepository tandaVitalRepository;

    @Override
    public TandaVital save(TandaVital tandaVital) {
        return tandaVitalRepository.save(tandaVital);
    }

    @Override
    public Optional<TandaVital> findByAppointmentId(Long appointmentId) {
        return tandaVitalRepository.findByAppointmentId(appointmentId);
    }

    @Override
    public List<TandaVital> findAll() {
        return tandaVitalRepository.findAll();
    }
}
