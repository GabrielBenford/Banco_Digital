package com.example.demo.DTOs.Request;

import jakarta.validation.constraints.NotBlank;

public record PixRequestDTO(

        @NotBlank
        String chavePix){
}
