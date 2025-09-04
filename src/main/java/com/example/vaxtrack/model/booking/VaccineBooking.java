package com.example.vaxtrack.model.booking;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Table;

import java.time.LocalDate;

@Data
@Table("vaccine_bookings")
public class VaccineBooking {
    @Id
    private Long id;
    private Long childId;     // Reference to child
    private Long parentId;    // Reference to parent
    private Long clinicId;    // Reference to clinic
    private Long doctorId;    //  initially null, clinic assigns later
    private LocalDate date;   // Booking date
    private String vaccineType;
    private String status;
}
