package com.example.demo.Controllers;


import com.example.demo.DTOs.Request.PixRequestDTO;
import com.example.demo.DTOs.Response.TransactionResponse;
import com.example.demo.Service.TransactionService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;

@RestController
@RequestMapping("/v4/transaction")
@RequiredArgsConstructor
public class TransactionController {

    private final TransactionService transactionService;


    @PostMapping("/{id}/pix")
    @ResponseStatus(HttpStatus.CREATED)
    public ResponseEntity<String> pixTransaction(@PathVariable Long id,
                                                 @RequestBody @Valid PixRequestDTO pix,
                                                 @RequestParam BigDecimal amount,
                                                 @RequestHeader("Idempotency-Key") String idempotencyKey) {
        TransactionResponse response = transactionService.pixTransaction(pix, id, amount, idempotencyKey);
        return ResponseEntity.status(HttpStatus.CREATED).body(response.description() + ".  Status: " + response.status());
    }
}
