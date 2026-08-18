package com.example.demo.Enums;

import jakarta.validation.constraints.NotBlank;
import lombok.Getter;

@Getter
public enum BankBranchNumber {
   @NotBlank ITAU(341), @NotBlank NUBANK(260), @NotBlank BRADENTON(237), @NotBlank SANTANDER(27), @NotBlank CAIXA(104);

    private final int bankBranchNumber;


    BankBranchNumber(int bankBranchNumber) {
        this.bankBranchNumber = bankBranchNumber;
    }
}