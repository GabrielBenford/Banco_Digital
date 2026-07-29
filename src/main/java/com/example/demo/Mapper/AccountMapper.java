package com.example.demo.Mapper;

import com.example.demo.DTOs.AccountResponseDTO;
import com.example.demo.Entity.AccountEntity;

public class AccountMapper {

    public static AccountResponseDTO toDTO(AccountEntity accountEntity){
        return new AccountResponseDTO(
                accountEntity.getBalance(),
                accountEntity.getAccountStatus()
        );
    }
}
