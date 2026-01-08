package com.clinic.system.service;

import com.clinic.system.model.Dokter;
import java.util.List;
import java.util.Optional;

public interface DokterService {
    List<Dokter> getAllDokter();

    Optional<Dokter> getDokterById(Long id);

    Dokter saveDokter(Dokter dokter);

    void deleteDokter(Long id);
}
