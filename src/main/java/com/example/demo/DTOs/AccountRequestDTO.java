package com.example.demo.DTOs;

import com.example.demo.Enums.AccountStatus;
import jakarta.validation.constraints.NotBlank;

import java.math.BigDecimal;

public record AccountRequestDTO(
        @NotBlank
        int bankBranch,
        @NotBlank
        BigDecimal balance,
        @NotBlank
        AccountStatus accountStatus) {
}
