package com.clinic.system.controller;

import com.clinic.system.dto.AppointmentRequest;
import com.clinic.system.model.JanjiTemu;
import com.clinic.system.model.Dokter;
import com.clinic.system.model.Pasien;
import com.clinic.system.repository.DokterRepository;
import com.clinic.system.repository.PasienRepository;
import com.clinic.system.service.JanjiTemuService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/janji-temu")
@CrossOrigin(origins = "*")
@RequiredArgsConstructor
public class JanjiTemuController {

    private final JanjiTemuService janjiTemuService;
    private final PasienRepository pasienRepository;
    private final DokterRepository dokterRepository;

    @GetMapping
    public List<JanjiTemu> getAllJanjiTemu() {
        return janjiTemuService.getAllJanjiTemu();
    }

    @GetMapping("/today")
    public List<JanjiTemu> getJanjiTemuHariIni() {
        return janjiTemuService.getJanjiTemuHariIni();
    }

    @GetMapping("/queue")
    public List<JanjiTemu> getAntrianHariIni() {
        return janjiTemuService.getAntrianHariIni();
    }

    @GetMapping("/{id}")
    public ResponseEntity<JanjiTemu> getJanjiTemuById(@PathVariable Long id) {
        return janjiTemuService.getJanjiTemuById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<?> createJanjiTemu(@RequestBody AppointmentRequest request) {
        Long patientId = request.getPatientIdResolved();
        Long doctorId = request.getDoctorIdResolved();

        if (patientId == null) {
            return ResponseEntity.badRequest().body("Pasien ID diperlukan");
        }

        Pasien pasien = pasienRepository.findById(patientId).orElse(null);
        if (pasien == null) {
            return ResponseEntity.badRequest().body("Pasien tidak ditemukan dengan ID: " + patientId);
        }

        Dokter dokter = null;
        if (doctorId != null) {
            dokter = dokterRepository.findById(doctorId).orElse(null);
        }

        JanjiTemu janjiTemu = new JanjiTemu();
        janjiTemu.setPatient(pasien);
        janjiTemu.setDoctor(dokter);
        janjiTemu.setAppointmentDate(request.getAppointmentDate());
        janjiTemu.setAppointmentTime(request.getAppointmentTime());
        janjiTemu.setStatus(request.getStatus());

        return ResponseEntity.ok(janjiTemuService.saveJanjiTemu(janjiTemu));
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> updateJanjiTemu(@PathVariable Long id, @RequestBody AppointmentRequest request) {
        JanjiTemu existing = janjiTemuService.getJanjiTemuById(id).orElse(null);
        if (existing == null) {
            return ResponseEntity.notFound().build();
        }

        Long patientId = request.getPatientIdResolved();
        Long doctorId = request.getDoctorIdResolved();

        if (patientId != null) {
            Pasien pasien = pasienRepository.findById(patientId).orElse(null);
            if (pasien != null)
                existing.setPatient(pasien);
        }
        if (doctorId != null) {
            Dokter dokter = dokterRepository.findById(doctorId).orElse(null);
            if (dokter != null)
                existing.setDoctor(dokter);
        }

        if (request.getAppointmentDate() != null)
            existing.setAppointmentDate(request.getAppointmentDate());
        if (request.getAppointmentTime() != null)
            existing.setAppointmentTime(request.getAppointmentTime());
        if (request.getStatus() != null)
            existing.setStatus(request.getStatus());

        return ResponseEntity.ok(janjiTemuService.saveJanjiTemu(existing));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteJanjiTemu(@PathVariable Long id) {
        janjiTemuService.deleteJanjiTemu(id);
        return ResponseEntity.ok().build();
    }
}
