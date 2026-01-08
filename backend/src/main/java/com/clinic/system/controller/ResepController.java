package com.clinic.system.controller;

import com.clinic.system.model.Resep;
import com.clinic.system.service.ResepService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/resep")
@CrossOrigin(origins = "*")
@RequiredArgsConstructor
public class ResepController {

    private final ResepService resepService;

    @GetMapping
    public List<Resep> getAllResep() {
        return resepService.getAllResep();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Resep> getResepById(@PathVariable Long id) {
        return resepService.getResepById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public Resep createResep(@RequestBody Resep resep) {
        return resepService.saveResep(resep);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Resep> updateResep(@PathVariable Long id,
            @RequestBody Resep resep) {
        resep.setId(id);
        return ResponseEntity.ok(resepService.saveResep(resep));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteResep(@PathVariable Long id) {
        resepService.deleteResep(id);
        return ResponseEntity.ok().build();
    }
}
