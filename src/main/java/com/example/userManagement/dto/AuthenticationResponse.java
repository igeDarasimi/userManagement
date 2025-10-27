package com.example.userManagement.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

// This class represents the response sent back after login
@Data
@AllArgsConstructor
public class AuthenticationResponse {
    private String token;
}
