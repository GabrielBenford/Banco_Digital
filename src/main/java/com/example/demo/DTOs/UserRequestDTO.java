package com.example.demo.DTOs;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import org.antlr.v4.runtime.misc.NotNull;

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
