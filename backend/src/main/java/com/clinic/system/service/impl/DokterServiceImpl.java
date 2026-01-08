package com.clinic.system.service.impl;

import com.clinic.system.model.Dokter;
import com.clinic.system.repository.DokterRepository;
import com.clinic.system.service.DokterService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class DokterServiceImpl implements DokterService {

    private final DokterRepository dokterRepository;

    @Override
    public List<Dokter> getAllDokter() {
        return dokterRepository.findAll();
    }

    @Override
    public Optional<Dokter> getDokterById(Long id) {
        return dokterRepository.findById(id);
    }

    @Override
    public Dokter saveDokter(Dokter dokter) {
        return dokterRepository.save(dokter);
    }

    @Override
    public void deleteDokter(Long id) {
        dokterRepository.deleteById(id);
    }
}
