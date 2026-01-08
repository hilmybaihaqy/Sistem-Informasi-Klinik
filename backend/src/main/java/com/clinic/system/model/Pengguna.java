package com.clinic.system.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = true)
@Entity
@Table(name = "tabel_pengguna")
public class Pengguna extends EntitasDasar {

    private String username;
    private String password; // In real app, this should be hashed
    private String role; // ADMIN, DOCTOR, STAFF, PATIENT

    // Optional: link to Person if needed, but for simplicity we keep it loose or by
    // ID
    private Long associatedPersonId;
}
