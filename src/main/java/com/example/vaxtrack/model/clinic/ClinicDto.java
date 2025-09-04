package com.example.vaxtrack.model.clinic;

import lombok.Data;
import java.util.List;

@Data
public class ClinicDto {
    private Long id;
    private String name;
    private String address;
    private String location;
    private String phoneNumber;
    private List<Long> doctorIds; // Linked doctors

    // Authentication fields
    private String username;
    private String password;
}
