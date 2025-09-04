package com.example.vaxtrack.model.vaccine;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Table;

@Data
@Table("vaccines")
public class Vaccine {
    @Id
    private Long id;
    private String name;
    private String description;
    private Long clinicId;
    private Long doctorId;
}
