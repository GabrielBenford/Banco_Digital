package com.example.demo.DTOs.Request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public record UserRequestDTO(@NotBlank
                             String fullName,
                             @NotBlank
                             @Email
                             String email,
                             @NotBlank
                             String phoneNumber,
                             @NotBlank
                             String cpf,
                             @NotBlank
                             String password) {
}
