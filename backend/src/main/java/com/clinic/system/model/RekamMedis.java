package com.clinic.system.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = true)
@Entity
@Table(name = "tabel_rekam_medis")
public class RekamMedis extends EntitasDasar {

    @ManyToOne
    private JanjiTemu appointment;

    @Column(columnDefinition = "TEXT")
    private String complaint; // Keluhan

    @Column(columnDefinition = "TEXT")
    private String diagnosis; // Diagnosa

    @Column(columnDefinition = "TEXT")
    private String action; // Tindakan

    private String notes;
}
