package com.example.vaxtrack.model.assignment;

import lombok.Data;
import org.springframework.data.relational.core.mapping.Table;

@Data
@Table("assign_booking")
public class AssignDoctorRequest {
    private Long bookingId;
    private Long doctorId;

}
