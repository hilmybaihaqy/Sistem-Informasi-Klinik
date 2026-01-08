package com.clinic.system.service.impl;

import com.clinic.system.model.Resep;
import com.clinic.system.repository.ResepRepository;
import com.clinic.system.service.ResepService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class ResepServiceImpl implements ResepService {

    private final ResepRepository resepRepository;

    @Override
    public List<Resep> getAllResep() {
        return resepRepository.findAll();
    }

    @Override
    public Optional<Resep> getResepById(Long id) {
        return resepRepository.findById(id);
    }

    @Override
    public Resep saveResep(Resep resep) {
        return resepRepository.save(resep);
    }

    @Override
    public void deleteResep(Long id) {
        resepRepository.deleteById(id);
    }
}
