package com.clinic.system.model;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.time.LocalDate;
import java.time.LocalTime;

@Data
@EqualsAndHashCode(callSuper = true)
@Entity
@Table(name = "tabel_janji_temu")
public class JanjiTemu extends EntitasDasar {

    @ManyToOne
    private Pasien patient;

    @ManyToOne
    private Dokter doctor;

    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate appointmentDate;

    @JsonFormat(pattern = "HH:mm")
    private LocalTime appointmentTime;

    @Enumerated(EnumType.STRING)
    private AppointmentStatus status;

    public enum AppointmentStatus {
        TERDAFTAR, // Patient registered
        ANTRI, // Waiting in queue
        DIPERIKSA, // Being examined by doctor
        SELESAI // Examination complete
    }
}
