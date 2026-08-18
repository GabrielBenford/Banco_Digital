package com.example.demo.Controllers;


import com.example.demo.DTOs.Request.AccountRequestDTO;
import com.example.demo.DTOs.Response.AccountResponseDTO;
import com.example.demo.Service.AccountService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/v2/account")
@RequiredArgsConstructor
public class AccountController {

    private final AccountService accountService;

   @GetMapping("/{id}")
   @ResponseStatus(HttpStatus.OK)
   public AccountResponseDTO getAccountByID(@PathVariable @Valid Long id) {
         return accountService.findAccountById(id);
    }

   @PostMapping
   @ResponseStatus(HttpStatus.CREATED)
   public ResponseEntity<String> createAccount(@RequestBody @Valid AccountRequestDTO accountRequestDTO) {
        accountService.createAccount(accountRequestDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body("Account created successfully");
    }

   @PutMapping("/{id}")
   @ResponseStatus(HttpStatus.ACCEPTED)
   public ResponseEntity<String> updateAccount(@RequestBody @Valid AccountRequestDTO accountRequestDTO, @PathVariable @Valid Long id) {
        accountService.updateBankAccount(accountRequestDTO, id);
        return ResponseEntity.status(HttpStatus.ACCEPTED).body("Account updated successfully");
    }

   @DeleteMapping("/{id}")
   @ResponseStatus(HttpStatus.NO_CONTENT)
   public ResponseEntity<String> deleteAccount(@PathVariable @Valid Long id) {
        accountService.deleteBankAccount(id);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).body("Account deleted successfully");
    }

}
