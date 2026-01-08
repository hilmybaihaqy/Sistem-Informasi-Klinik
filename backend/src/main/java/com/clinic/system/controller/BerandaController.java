package com.clinic.system.controller;

import com.clinic.system.service.JanjiTemuService;
import com.clinic.system.service.DokterService;
import com.clinic.system.service.ObatService;
import com.clinic.system.service.PasienService;
import lombok.Data;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/beranda")
@CrossOrigin(origins = "*")
@RequiredArgsConstructor
public class BerandaController {

    private final PasienService pasienService;
    private final DokterService dokterService;
    private final JanjiTemuService janjiTemuService;
    private final ObatService obatService;

    @GetMapping("/metrics")
    public DashboardMetrics getMetrics() {
        DashboardMetrics metrics = new DashboardMetrics();
        metrics.setTotalPatients(pasienService.getAllPasien().size());
        metrics.setTotalDoctors(dokterService.getAllDokter().size());
        metrics.setTotalAppointments(janjiTemuService.getAllJanjiTemu().size());
        metrics.setLowStockMedicines(obatService.getObatStokSedikit().size());
        return metrics;
    }

    @Data
    public static class DashboardMetrics {
        private int totalPatients;
        private int totalDoctors;
        private int totalAppointments;
        private int lowStockMedicines;
    }
}
