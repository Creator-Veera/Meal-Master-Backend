package com.creator_veera.mealmaster.dto;

import lombok.Data;

@Data
public class LoginRequest {
    private String email;
    private String password;
}
