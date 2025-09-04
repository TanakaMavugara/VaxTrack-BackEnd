package com.example.vaxtrack.model.parent;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Table;

@Data
@Table("parents")
public class Parent {
    @Id
    private Long id;
    private String firstName;
    private String lastName;
    private String email;
    private String phoneNumber;

    // Authentication fields
    private String username;
    private String password;
}
