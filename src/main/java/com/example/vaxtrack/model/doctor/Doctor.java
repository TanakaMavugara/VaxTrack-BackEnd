package com.example.vaxtrack.model.doctor;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Column;
import org.springframework.data.relational.core.mapping.Table;

@Data
@Table("doctors")
public class Doctor {
    @Id
    private Long id;

    @Column("first_name")
    private String firstName;

    @Column("last_name")
    private String lastName;

    @Column("specialization")
    private String specialization;

    @Column("email")
    private String email;

    @Column("phone_number")
    private String phoneNumber;

    @Column("clinic_id")
    private Long clinicId;

    private String username;
    private String password;
}

