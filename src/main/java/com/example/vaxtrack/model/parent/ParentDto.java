package com.example.vaxtrack.model.parent;

import lombok.Data;
import java.util.List;

@Data
public class ParentDto {
    private Long id;
    private String firstName;
    private String lastName;
    private String email;
    private String phoneNumber;
    private List<Long> childrenIds; // List of linked children

    // Authentication fields
    private String username;
    private String password;

}
