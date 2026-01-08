package com.clinic.system.service;

import com.clinic.system.model.Obat;
import java.util.List;
import java.util.Optional;

public interface ObatService {
    List<Obat> getAllObat();

    Optional<Obat> getObatById(Long id);

    Obat saveObat(Obat obat);

    void deleteObat(Long id);

    List<Obat> getObatStokSedikit();
}
