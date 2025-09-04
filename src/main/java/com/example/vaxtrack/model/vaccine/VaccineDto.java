package com.example.vaxtrack.model.vaccine;

import lombok.Data;

@Data
public class VaccineDto {
    private Long id;
    private String name;
    private String description;
    private Long clinicId; // hospital/clinic where it's available
    private Long doctorId; // responsible doctor
}
