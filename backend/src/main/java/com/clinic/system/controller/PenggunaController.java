package com.clinic.system.controller;

import com.clinic.system.model.Pengguna;
import com.clinic.system.service.PenggunaService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/pengguna")
@CrossOrigin(origins = "*")
@RequiredArgsConstructor
public class PenggunaController {

    private final PenggunaService penggunaService;

    @GetMapping
    public ResponseEntity<List<Pengguna>> getAllUsers() {
        return ResponseEntity.ok(penggunaService.findAll());
    }

    @PostMapping
    public ResponseEntity<?> createUser(@RequestBody Pengguna user) {
        try {
            Pengguna created = penggunaService.createUser(user);
            return ResponseEntity.ok(created);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteUser(@PathVariable Long id) {
        try {
            penggunaService.deleteUser(id);
            return ResponseEntity.noContent().build();
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Gagal menghapus user: " + e.getMessage());
        }
    }
}
