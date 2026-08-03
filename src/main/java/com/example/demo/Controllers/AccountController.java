package com.example.demo.Controllers;


import com.example.demo.DTOs.AccountRequestDTO;
import com.example.demo.Service.AccountService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/V2/account")
@RequiredArgsConstructor
public class AccountController {

    private final AccountService accountService;

   @GetMapping("/{id}")
   @ResponseStatus(HttpStatus.OK)
   public void getAccountByID(@PathVariable @Valid Long id) {
        accountService.findAccountById(id);
    }

   @PostMapping
   @ResponseStatus(HttpStatus.CREATED)
   public void createAccount(@RequestBody @Valid AccountRequestDTO accountRequestDTO) {
        accountService.createAccount(accountRequestDTO);
    }

   @PutMapping("/{id}")
   @ResponseStatus(HttpStatus.ACCEPTED)
   public void updateAccount(@RequestBody @Valid AccountRequestDTO accountRequestDTO, @PathVariable @Valid Long id) {
        accountService.updateBankAccount(accountRequestDTO, id);
    }

   @DeleteMapping("/{id}")
   @ResponseStatus(HttpStatus.NO_CONTENT)
   public void deleteAccount(@PathVariable @Valid Long id) {
        accountService.deleteBankAccount(id);
    }

}
