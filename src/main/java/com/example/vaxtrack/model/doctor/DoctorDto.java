package com.example.vaxtrack.model.doctor;

import lombok.Data;

@Data
public class DoctorDto {
    private Long id;
    private String firstName;
    private String lastName;
    private String specialization;
    private String email;
    private String phoneNumber;
    private Long hospitalId; // link to hospital

    // Authentication fields
    private String username;
    private String password;
}
