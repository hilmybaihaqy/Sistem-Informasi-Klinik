package com.clinic.system.service.impl;

import com.clinic.system.model.Pasien;
import com.clinic.system.repository.PasienRepository;
import com.clinic.system.service.PasienService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class PasienServiceImpl implements PasienService {

    private final PasienRepository pasienRepository;

    @Override
    public List<Pasien> getAllPasien() {
        return pasienRepository.findAll();
    }

    @Override
    public Optional<Pasien> getPasienById(Long id) {
        return pasienRepository.findById(id);
    }

    @Override
    public Pasien savePasien(Pasien pasien) {
        return pasienRepository.save(pasien);
    }

    @Override
    public void deletePasien(Long id) {
        pasienRepository.deleteById(id);
    }
}
