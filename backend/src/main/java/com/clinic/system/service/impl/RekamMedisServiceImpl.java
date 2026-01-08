package com.clinic.system.service.impl;

import com.clinic.system.model.RekamMedis;
import com.clinic.system.repository.RekamMedisRepository;
import com.clinic.system.service.RekamMedisService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class RekamMedisServiceImpl implements RekamMedisService {

    private final RekamMedisRepository rekamMedisRepository;

    @Override
    public RekamMedis save(RekamMedis rekamMedis) {
        return rekamMedisRepository.save(rekamMedis);
    }

    @Override
    public Optional<RekamMedis> findByAppointmentId(Long appointmentId) {
        return rekamMedisRepository.findByAppointmentId(appointmentId);
    }

    @Override
    public List<RekamMedis> findAll() {
        return rekamMedisRepository.findAll();
    }
}
