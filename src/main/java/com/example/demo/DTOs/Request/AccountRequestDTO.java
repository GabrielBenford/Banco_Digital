package com.example.demo.DTOs.Request;

import com.example.demo.Enums.AccountStatus;
import com.example.demo.Enums.BankBranchNumber;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;

import java.math.BigDecimal;

public record AccountRequestDTO(
        @NotNull
        BankBranchNumber bankBranch,
        @NotNull
        @PositiveOrZero
        BigDecimal balance,
        @NotNull
        AccountStatus accountStatus) {
}
