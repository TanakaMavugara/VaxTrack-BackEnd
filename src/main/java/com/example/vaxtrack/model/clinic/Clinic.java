package com.example.vaxtrack.model.clinic;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Table;

@Data
@Table("clinics")
public class Clinic {
    @Id
    private Long id;
    private String name;
    private String address;
    private String location;
    private String phoneNumber;

    // Authentication fields
    private String username;
    private String password;
}
