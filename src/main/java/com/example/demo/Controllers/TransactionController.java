package com.example.demo.Controllers;


import com.example.demo.DTOs.PixRequestDTO;
import com.example.demo.Enums.PixType;
import com.example.demo.Service.TransactionService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;

@RestController
@RequestMapping("/V3/transaction")
@RequiredArgsConstructor
public class TransactionController {

    private final TransactionService transactionService;


    @PostMapping("/{id}/pix")
    @ResponseStatus(HttpStatus.CREATED)
    public void pixTransaction(@PathVariable Long id, @RequestBody @Valid PixRequestDTO pix, @RequestParam BigDecimal amount) {
        transactionService.pixTransaction(pix, id, amount);
    }
}
