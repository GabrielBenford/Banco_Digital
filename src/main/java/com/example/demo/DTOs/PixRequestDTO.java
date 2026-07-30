package com.example.demo.DTOs;

import com.example.demo.Enums.PixType;
import com.example.demo.Enums.Status;
import jakarta.validation.constraints.NotBlank;

public record PixRequestDTO(
        @NotBlank
        PixType pixType,
        @NotBlank
        String chavePix,
        @NotBlank
        Status status){
}
