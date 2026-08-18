package com.example.demo.DTOs.Response;

import com.example.demo.Enums.AccountStatus;

import java.math.BigDecimal;

public record AccountResponseDTO(Long id, BigDecimal balance, AccountStatus accountStatus) {
}
