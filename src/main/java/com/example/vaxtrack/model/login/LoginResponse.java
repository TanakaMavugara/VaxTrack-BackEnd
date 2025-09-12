package com.example.vaxtrack.model.login;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class LoginResponse {
    private String accessToken;
    private String refreshToken;
    private String role;
    private String message;

    // Convenience constructor for error cases
    public LoginResponse(String message, String tokenOrNull) {
        this.message = message;
        this.accessToken = tokenOrNull;
    }
}
