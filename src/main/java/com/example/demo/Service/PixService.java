package com.example.demo.Service;
import com.example.demo.DTOs.AccountRequestDTO;
import com.example.demo.DTOs.PixRequestDTO;
import com.example.demo.Entity.AccountEntity;
import com.example.demo.Entity.PixEntity;
import com.example.demo.Enums.AccountStatus;
import com.example.demo.Enums.PixType;
import com.example.demo.Enums.Status;
import com.example.demo.Repository.PixRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

@Service
@RequiredArgsConstructor
public class PixService {

    private final PixRepository pixRepository;

    public void checkingDestinyAccount(AccountRequestDTO account) {
      if(account.accountStatus() != AccountStatus.ACTIVE) {
          throw new IllegalArgumentException("Account is not active");
      }
    }
    public void checkingOriginAccount(AccountRequestDTO account) {
        if (account.accountStatus() != AccountStatus.ACTIVE) {
            throw new IllegalArgumentException("Account is not active");
        }
    }
    public void checkingPixStatus(PixRequestDTO pix){

        if(pix.status()== Status.FAILED || pix.status()== Status.CANCELLED){
            throw new IllegalArgumentException("Pix is not active");
        }

    }
    public void validandoSaldo(BigDecimal valor, AccountRequestDTO account) {
        if (account.balance().compareTo(valor) < 0) {
            throw new IllegalArgumentException("insuficient balance");
        }
    }

    public AccountEntity searchForPixKey(String pixKey){

        PixEntity pix=pixRepository.findByChavePix(pixKey);
        if(pix == null) {
            throw new IllegalArgumentException("Chave Pix não encontrada");
        }
        return pix.getAccounts().getFirst();
    }

}

