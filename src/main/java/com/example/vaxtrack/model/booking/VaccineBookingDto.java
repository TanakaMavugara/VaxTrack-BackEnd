package com.example.vaxtrack.model.booking;

import lombok.Data;

import java.time.LocalDate;

@Data
public class VaccineBookingDto {
    private Long childId;
    private Long clinicId;
    private Long doctorId;
    private LocalDate date;
    private String vaccineType;
}
