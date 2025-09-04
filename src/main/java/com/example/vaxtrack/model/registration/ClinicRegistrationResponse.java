package com.example.vaxtrack.model.registration;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class ClinicRegistrationResponse {
    private String message;
    private Long id;
    private String name;
    private String address;
    private String location;
    private String phoneNumber;
    private String username;
}
