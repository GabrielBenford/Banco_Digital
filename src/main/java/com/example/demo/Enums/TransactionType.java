package com.example.demo.Enums;

import jakarta.validation.constraints.NotNull;

public enum TransactionType {@NotNull TRANSFER, @NotNull PIX, @NotNull WITHDRAW, @NotNull DEPOSIT
}
