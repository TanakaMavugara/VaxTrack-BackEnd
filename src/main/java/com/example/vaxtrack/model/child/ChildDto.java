package com.example.vaxtrack.model.child;

import lombok.Data;

import java.time.LocalDate;

@Data
public class ChildDto {
    private Long id;
    private String firstName;
    private String lastName;
    private LocalDate dateOfBirth;
    private String gender;
    private Long parentId;
}
