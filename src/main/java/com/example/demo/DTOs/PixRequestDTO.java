package com.example.demo.DTOs;

import com.example.demo.Enums.Status;
import com.example.demo.Enums.TransactionType;
import jakarta.validation.constraints.NotBlank;

public record PixRequestDTO(
        @NotBlank
        TransactionType pixType,
        @NotBlank
        String chavePix,
        @NotBlank
        Status status){
}
