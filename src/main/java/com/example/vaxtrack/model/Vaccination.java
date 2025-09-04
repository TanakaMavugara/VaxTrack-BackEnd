package com.example.vaxtrack.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Table;
import java.time.LocalDate;

@Table("vaccinations")
public class Vaccination {
    @Id
    private Long id;
    private String childName;
    private String vaccineName;
    private LocalDate vaccinationDate;

    // getters and setters
}
