package com.clinic.system.service;

import com.clinic.system.model.Pasien;
import java.util.List;
import java.util.Optional;

public interface PasienService {
    List<Pasien> getAllPasien();

    Optional<Pasien> getPasienById(Long id);

    Pasien savePasien(Pasien pasien);

    void deletePasien(Long id);
}
