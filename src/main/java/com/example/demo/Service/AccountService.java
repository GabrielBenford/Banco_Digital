package com.example.demo.Service;

import com.example.demo.DTOs.AccountRequestDTO;
import com.example.demo.DTOs.AccountResponseDTO;
import com.example.demo.Entity.AccountEntity;
import com.example.demo.Mapper.AccountMapper;
import com.example.demo.Repository.AccountRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AccountService {

    private final AccountRepository accountRepository;

    public AccountResponseDTO findAccountById(Long id){
      return accountRepository.findById(id).map(AccountMapper::toDTO).orElseThrow(() -> new RuntimeException("Account not found"));

    }


    public void createAccount(AccountRequestDTO accountRequestDTO) {
        var accountEntity = AccountEntity.builder()
                .bankBranch(accountRequestDTO.bankBranch())
                .balance(accountRequestDTO.balance())
                .accountStatus(accountRequestDTO.accountStatus())
                .build();
        accountRepository.save(accountEntity);

    }

    public void updateBankAccount(AccountRequestDTO accountRequestDTO, Long id){
        AccountEntity account= accountRepository.findById(id).orElseThrow(() -> new RuntimeException("Account not found"));
        account.setBankBranch(accountRequestDTO.bankBranch());
        account.setBalance(accountRequestDTO.balance());
        account.setAccountStatus(accountRequestDTO.accountStatus());
        accountRepository.save(account);

    }

    public void deleteBankAccount(Long id){
        accountRepository.findById(id).orElseThrow(() -> new RuntimeException("Account not found"));
        accountRepository.deleteById(id);


    }
}
