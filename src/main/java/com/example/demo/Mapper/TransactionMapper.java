package com.example.demo.Mapper;

import com.example.demo.DTOs.Response.TransactionResponse;
import com.example.demo.Entity.TransactionEntity;

public class TransactionMapper {



    public static TransactionResponse toDTO(TransactionEntity transactionEntity){
        return new TransactionResponse(
                transactionEntity.getDescription(),
                transactionEntity.getStatus()
        );
    }
}
