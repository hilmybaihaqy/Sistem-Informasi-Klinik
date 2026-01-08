package com.clinic.system.model;

import jakarta.persistence.Entity;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.util.List;

@Data
@EqualsAndHashCode(callSuper = true)
@Entity
@Table(name = "tabel_resep")
public class Resep extends EntitasDasar {

    @ManyToOne
    private JanjiTemu appointment;

    @ManyToMany
    private List<Obat> medicines;

    private String notes;
    private String status; // Created, Dispensed
}
