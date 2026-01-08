package com.clinic.system.controller;

import com.clinic.system.model.RekamMedis;
import com.clinic.system.service.RekamMedisService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/rekam-medis")
@CrossOrigin(origins = "*")
@RequiredArgsConstructor
public class RekamMedisController {

    private final RekamMedisService rekamMedisService;

    @GetMapping
    public List<RekamMedis> getAll() {
        return rekamMedisService.findAll();
    }

    @GetMapping("/appointment/{appointmentId}")
    public ResponseEntity<RekamMedis> getByJanjiTemu(@PathVariable Long appointmentId) {
        return rekamMedisService.findByAppointmentId(appointmentId)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public RekamMedis create(@RequestBody RekamMedis rekamMedis) {
        return rekamMedisService.save(rekamMedis);
    }
}
