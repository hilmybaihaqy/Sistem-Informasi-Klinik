package com.clinic.system.model;

import jakarta.persistence.Entity;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = true)
@Entity
@Table(name = "tabel_tanda_vital")
public class TandaVital extends EntitasDasar {

    @ManyToOne
    private JanjiTemu appointment;

    private String bloodPressure; // e.g., "120/80"
    private Double temperature; // in Celsius
    private Double weight; // in kg
    private String notes;
}
