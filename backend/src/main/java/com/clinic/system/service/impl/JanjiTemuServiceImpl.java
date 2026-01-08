package com.clinic.system.service.impl;

import com.clinic.system.model.JanjiTemu;
import com.clinic.system.repository.JanjiTemuRepository;
import com.clinic.system.service.JanjiTemuService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class JanjiTemuServiceImpl implements JanjiTemuService {

    private final JanjiTemuRepository janjiTemuRepository;

    @Override
    public List<JanjiTemu> getAllJanjiTemu() {
        return janjiTemuRepository.findAll();
    }

    @Override
    public Optional<JanjiTemu> getJanjiTemuById(Long id) {
        return janjiTemuRepository.findById(id);
    }

    @Override
    public JanjiTemu saveJanjiTemu(JanjiTemu janjiTemu) {
        return janjiTemuRepository.save(janjiTemu);
    }

    @Override
    public void deleteJanjiTemu(Long id) {
        janjiTemuRepository.deleteById(id);
    }

    @Override
    public List<JanjiTemu> getJanjiTemuHariIni() {
        return janjiTemuRepository.findByAppointmentDate(java.time.LocalDate.now());
    }

    @Override
    public List<JanjiTemu> getAntrianHariIni() {
        return janjiTemuRepository.findByAppointmentDateAndStatus(
                java.time.LocalDate.now(),
                JanjiTemu.AppointmentStatus.ANTRI);
    }
}
