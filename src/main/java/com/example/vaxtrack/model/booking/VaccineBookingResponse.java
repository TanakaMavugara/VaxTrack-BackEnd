package com.example.vaxtrack.model.booking;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.time.LocalDate;

@Data
@AllArgsConstructor
public class VaccineBookingResponse {
    private String message;
    private Long id;
    private Long childId;
    private Long parentId;
    private Long clinicId;
    private Long doctorId;
    private LocalDate date;
    private String vaccineType;
}
