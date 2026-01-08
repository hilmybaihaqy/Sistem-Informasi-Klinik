package com.clinic.system.dto;

import com.clinic.system.model.JanjiTemu.AppointmentStatus;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

import java.time.LocalDate;
import java.time.LocalTime;

@Data
public class AppointmentRequest {
    private Long id;
    private Long patientId;
    private Long doctorId;

    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate appointmentDate;

    @JsonFormat(pattern = "HH:mm:ss")
    private LocalTime appointmentTime;

    private AppointmentStatus status;

    // Nested object support for frontend compatibility
    private PatientRef patient;
    private DoctorRef doctor;

    @Data
    public static class PatientRef {
        private Long id;
    }

    @Data
    public static class DoctorRef {
        private Long id;
    }

    public Long getPatientIdResolved() {
        if (patientId != null)
            return patientId;
        if (patient != null)
            return patient.getId();
        return null;
    }

    public Long getDoctorIdResolved() {
        if (doctorId != null)
            return doctorId;
        if (doctor != null)
            return doctor.getId();
        return null;
    }
}
