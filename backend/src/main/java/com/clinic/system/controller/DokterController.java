package com.clinic.system.controller;

import com.clinic.system.dto.DoctorRequest;
import com.clinic.system.model.Pengguna;
import com.clinic.system.model.Dokter;
import com.clinic.system.repository.PenggunaRepository;
import com.clinic.system.service.DokterService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/dokter")
@CrossOrigin(origins = "*")
@RequiredArgsConstructor
public class DokterController {

    private final DokterService dokterService;
    private final PenggunaRepository penggunaRepository;

    @GetMapping
    public List<Dokter> getAllDokter() {
        return dokterService.getAllDokter();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Dokter> getDokterById(@PathVariable Long id) {
        return dokterService.getDokterById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<?> createDokter(@RequestBody DoctorRequest request) {
        // Validate username and password
        if (request.getUsername() == null || request.getUsername().isEmpty()) {
            return ResponseEntity.badRequest().body("Username is required for doctor account");
        }
        if (request.getPassword() == null || request.getPassword().isEmpty()) {
            return ResponseEntity.badRequest().body("Password is required for doctor account");
        }

        // Check if username already exists
        if (penggunaRepository.findByUsername(request.getUsername()).isPresent()) {
            return ResponseEntity.badRequest().body("Username already exists");
        }

        // Create Doctor entity
        Dokter dokter = new Dokter();
        dokter.setFirstName(request.getFirstName());
        dokter.setLastName(request.getLastName());
        dokter.setSpecialization(request.getSpecialization());
        dokter.setPhoneNumber(request.getPhoneNumber());
        dokter.setSchedule(request.getSchedule());

        Dokter savedDokter = dokterService.saveDokter(dokter);

        // Create linked user account
        Pengguna doctorUser = new Pengguna();
        doctorUser.setUsername(request.getUsername());
        doctorUser.setPassword(request.getPassword()); // In production, hash this!
        doctorUser.setRole("DOCTOR");
        doctorUser.setAssociatedPersonId(savedDokter.getId());
        penggunaRepository.save(doctorUser);

        // Return response with doctor info and account info
        Map<String, Object> response = new HashMap<>();
        response.put("doctor", savedDokter);
        response.put("username", request.getUsername());
        response.put("message", "Doctor and account created successfully");

        return ResponseEntity.ok(response);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Dokter> updateDokter(@PathVariable Long id, @RequestBody Dokter dokter) {
        dokter.setId(id);
        return ResponseEntity.ok(dokterService.saveDokter(dokter));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteDokter(@PathVariable Long id) {
        // Also delete the linked user account
        penggunaRepository.findAll().stream()
                .filter(u -> id.equals(u.getAssociatedPersonId()) && "DOCTOR".equals(u.getRole()))
                .findFirst()
                .ifPresent(penggunaRepository::delete);

        dokterService.deleteDokter(id);
        return ResponseEntity.ok().build();
    }
}
