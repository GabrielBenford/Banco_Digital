package com.example.demo.DTOs;

import com.example.demo.Enums.AccountStatus;

import java.math.BigDecimal;

public record AccountRequestDTO(int bankBranch, BigDecimal balance, AccountStatus accountStatus) {
}
