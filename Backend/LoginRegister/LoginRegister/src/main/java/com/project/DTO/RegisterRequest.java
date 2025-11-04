package com.project.DTO;


import lombok.Data;

@Data
public class RegisterRequest {
    private String otp;
    private String email;
    private String password;
}
