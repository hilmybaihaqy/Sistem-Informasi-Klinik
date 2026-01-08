package com.clinic.system.controller;

import com.clinic.system.model.Pengguna;
import com.clinic.system.service.PenggunaService;
import lombok.Data;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/otentikasi")
@CrossOrigin(origins = "*")
@RequiredArgsConstructor
public class OtentikasiController {

    private final PenggunaService penggunaService;

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest loginRequest) {
        boolean isValid = penggunaService.validateUser(loginRequest.getUsername(), loginRequest.getPassword());
        if (isValid) {
            Pengguna user = penggunaService.findByUsername(loginRequest.getUsername()).get();
            // In a real app, return JWT token here
            return ResponseEntity.ok(user);
        } else {
            return ResponseEntity.status(401).body("Kredensial tidak valid");
        }
    }

    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody Pengguna user) {
        if (penggunaService.findByUsername(user.getUsername()).isPresent()) {
            return ResponseEntity.badRequest().body("Username sudah ada");
        }
        return ResponseEntity.ok(penggunaService.registerUser(user));
    }

    @Data
    public static class LoginRequest {
        private String username;
        private String password;
    }
}
