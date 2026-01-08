package com.clinic.system.controller;

import com.clinic.system.model.Obat;
import com.clinic.system.service.ObatService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/obat")
@CrossOrigin(origins = "*")
@RequiredArgsConstructor
public class ObatController {

    private final ObatService obatService;

    @GetMapping
    public List<Obat> getAllObat() {
        return obatService.getAllObat();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Obat> getObatById(@PathVariable Long id) {
        return obatService.getObatById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public Obat createObat(@RequestBody Obat obat) {
        return obatService.saveObat(obat);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Obat> updateObat(@PathVariable Long id, @RequestBody Obat obat) {
        obat.setId(id);
        return ResponseEntity.ok(obatService.saveObat(obat));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteObat(@PathVariable Long id) {
        obatService.deleteObat(id);
        return ResponseEntity.ok().build();
    }

    @GetMapping("/low-stock")
    public List<Obat> getObatStokSedikit() {
        return obatService.getObatStokSedikit();
    }
}
