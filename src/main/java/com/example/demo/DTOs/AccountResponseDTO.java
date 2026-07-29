package com.example.demo.DTOs;

import com.example.demo.Enums.AccountStatus;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.validation.constraints.NotBlank;

import java.math.BigDecimal;

public record AccountResponseDTO(

                            BigDecimal balance,
                            @Enumerated(EnumType.STRING)
                            @NotBlank
                            AccountStatus accountStatus) {
}
