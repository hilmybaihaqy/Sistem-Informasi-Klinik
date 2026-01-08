package com.clinic.system.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = true)
@Entity
@Table(name = "tabel_dokter")
public class Dokter extends Orang {

    private String specialization;
    private String schedule; // e.g., "Mon-Fri 09:00-17:00"
    private boolean isActive = true;
}
