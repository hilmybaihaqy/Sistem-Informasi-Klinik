package com.clinic.system.controller;

import com.clinic.system.model.Pasien;
import com.clinic.system.service.PasienService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/pasien")
@CrossOrigin(origins = "*") // Allow all origins for simplicity in dev
@RequiredArgsConstructor
public class PasienController {

    private final PasienService pasienService;

    @GetMapping
    public List<Pasien> getAllPasien() {
        return pasienService.getAllPasien();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Pasien> getPasienById(@PathVariable Long id) {
        return pasienService.getPasienById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public Pasien createPasien(@RequestBody Pasien pasien) {
        return pasienService.savePasien(pasien);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Pasien> updatePasien(@PathVariable Long id, @RequestBody Pasien pasien) {
        pasien.setId(id);
        return ResponseEntity.ok(pasienService.savePasien(pasien));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletePasien(@PathVariable Long id) {
        pasienService.deletePasien(id);
        return ResponseEntity.ok().build();
    }
}
