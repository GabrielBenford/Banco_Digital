package com.example.demo.Service;

import com.example.demo.DTOs.Request.AccountRequestDTO;
import com.example.demo.DTOs.Response.AccountResponseDTO;
import com.example.demo.Entity.AccountEntity;
import com.example.demo.Entity.UserEntity;
import com.example.demo.Exeption.BusinessException;
import com.example.demo.Mapper.AccountMapper;
import com.example.demo.Repository.AccountRepository;
import com.example.demo.Repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.Objects;

@Service
@RequiredArgsConstructor
public class AccountService {

    private final AccountRepository accountRepository;
    private final UserRepository userRepository;

    public AccountResponseDTO findAccountById(Long id){
        return accountRepository.findById(id).map(AccountMapper::toDTO).orElseThrow(() -> new BusinessException("Account not found"));

    }


    public void createAccount(AccountRequestDTO accountRequestDTO) {

        String email= Objects.requireNonNull(SecurityContextHolder.getContext().getAuthentication()).getName();

        UserEntity user= userRepository.findByEmail(email);
        if(user==null){
            throw new BusinessException("User not found");
        }

        var accountEntity = AccountEntity.builder()
                .bankBranch(accountRequestDTO.bankBranch())
                .balance(accountRequestDTO.balance())
                .accountStatus(accountRequestDTO.accountStatus())
                .user(user)
                .build();

        if(accountRequestDTO.bankBranch() == null){
            throw new BusinessException("This bank branch does not exist");
        }
        if(accountRequestDTO.balance().compareTo(BigDecimal.ZERO) <= 0){
            throw new BusinessException("Balance cannot be negative");
        }
        accountRepository.save(accountEntity);

    }

    public void updateBankAccount(AccountRequestDTO accountRequestDTO, Long id){
        AccountEntity account= accountRepository.findById(id).orElseThrow(() -> new BusinessException("Account not found"));
        account.setBankBranch(accountRequestDTO.bankBranch());
        account.setBalance(accountRequestDTO.balance());
        account.setAccountStatus(accountRequestDTO.accountStatus());
        accountRepository.save(account);

    }

    public void deleteBankAccount(Long id){
        accountRepository.findById(id).orElseThrow(() -> new BusinessException("Account not found"));
        accountRepository.deleteById(id);


    }
}
