package com.clinic.system.controller;

import com.clinic.system.model.TandaVital;
import com.clinic.system.service.TandaVitalService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/tanda-vital")
@CrossOrigin(origins = "*")
@RequiredArgsConstructor
public class TandaVitalController {

    private final TandaVitalService tandaVitalService;

    @GetMapping
    public List<TandaVital> getAll() {
        return tandaVitalService.findAll();
    }

    @GetMapping("/appointment/{appointmentId}")
    public ResponseEntity<TandaVital> getByJanjiTemu(@PathVariable Long appointmentId) {
        return tandaVitalService.findByAppointmentId(appointmentId)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public TandaVital create(@RequestBody TandaVital tandaVital) {
        return tandaVitalService.save(tandaVital);
    }
}
