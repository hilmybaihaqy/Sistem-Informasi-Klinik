package com.clinic.system.service;

import com.clinic.system.model.Resep;
import java.util.List;
import java.util.Optional;

public interface ResepService {
    List<Resep> getAllResep();

    Optional<Resep> getResepById(Long id);

    Resep saveResep(Resep resep);

    void deleteResep(Long id);
}
