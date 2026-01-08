package com.clinic.system.service;

import com.clinic.system.model.JanjiTemu;
import java.util.List;
import java.util.Optional;

public interface JanjiTemuService {
    List<JanjiTemu> getAllJanjiTemu();

    Optional<JanjiTemu> getJanjiTemuById(Long id);

    JanjiTemu saveJanjiTemu(JanjiTemu janjiTemu);

    void deleteJanjiTemu(Long id);

    List<JanjiTemu> getJanjiTemuHariIni();

    List<JanjiTemu> getAntrianHariIni();
}
