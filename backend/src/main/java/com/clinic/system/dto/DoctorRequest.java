package com.clinic.system.dto;

import lombok.Data;

@Data
public class DoctorRequest {
    // Doctor information
    private String firstName;
    private String lastName;
    private String specialization;
    private String phoneNumber;
    private String schedule;

    // User account information (for creating linked account)
    private String username;
    private String password;
}
