package com.example.demo.Controllers;

import com.example.demo.DTOs.Request.PixRequestDTO;
import com.example.demo.Service.PixService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/v3/pix")
@RequiredArgsConstructor
public class PixController {

    private final PixService pixService;

    @PostMapping("/accounts/{accountId}")
    @ResponseStatus(HttpStatus.CREATED)
    public void createPixKey(@PathVariable Long accountId, @Valid @RequestBody PixRequestDTO pixDTO) {
        pixService.createPixKey( pixDTO, accountId);
    }
}
