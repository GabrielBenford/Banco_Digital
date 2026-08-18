package com.example.demo.DTOs.Response;

import com.example.demo.Enums.Status;
public record TransactionResponse(String description, Status status) {
}
