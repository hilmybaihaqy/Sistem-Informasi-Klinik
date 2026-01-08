package com.clinic.system.service.impl;

import com.clinic.system.model.Obat;
import com.clinic.system.repository.ObatRepository;
import com.clinic.system.service.ObatService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ObatServiceImpl implements ObatService {

    private final ObatRepository obatRepository;

    @Override
    public List<Obat> getAllObat() {
        return obatRepository.findAll();
    }

    @Override
    public Optional<Obat> getObatById(Long id) {
        return obatRepository.findById(id);
    }

    @Override
    public Obat saveObat(Obat obat) {
        return obatRepository.save(obat);
    }

    @Override
    public void deleteObat(Long id) {
        obatRepository.deleteById(id);
    }

    @Override
    public List<Obat> getObatStokSedikit() {
        return obatRepository.findAll().stream()
                .filter(Obat::isLowStock)
                .collect(Collectors.toList());
    }
}
