package com.clinic.system.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.time.LocalDate;

@Data
@EqualsAndHashCode(callSuper = true)
@Entity
@Table(name = "tabel_pasien")
public class Pasien extends Orang {

    private LocalDate dateOfBirth;
    private String medicalHistory;
    private LocalDate lastVisitDate;
}
