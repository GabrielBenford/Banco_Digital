package com.example.demo.Service;

import com.example.demo.DTOs.Request.PixRequestDTO;
import com.example.demo.Entity.AccountEntity;
import com.example.demo.Entity.PixEntity;
import com.example.demo.Enums.Status;
import com.example.demo.Enums.TransactionType;
import com.example.demo.Exeption.BusinessException;
import com.example.demo.Exeption.ConflictException;
import com.example.demo.Repository.AccountRepository;
import com.example.demo.Repository.PixRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.Objects;

@Service
@RequiredArgsConstructor
public class PixService {
        private final PixRepository pixRepository;
        private final AccountRepository accountRepository;

        public void createPixKey(PixRequestDTO pixKeyRequestDTO, Long accountId) {
            String email = Objects.requireNonNull(SecurityContextHolder.getContext()
                            .getAuthentication())
                            .getName();

            AccountEntity account = accountRepository.findById(accountId)
                    .orElseThrow(() -> new BusinessException("Account not found"));

            if (!account.getUser().getEmail().equals(email)) {
                throw new BusinessException("You cannot create a PIX key for another user's account");
            }

            if (pixRepository.findByChavePix(pixKeyRequestDTO.chavePix()) != null) {
                throw new ConflictException("PIX key already exists");
            }

            PixEntity pix = PixEntity.builder()
                    .chavePix(pixKeyRequestDTO.chavePix())
                    .account(account)
                    .pixType(TransactionType.PIX)
                    .status(Status.COMPLETED)
                    .build();

            pixRepository.save(pix);
        }
}
