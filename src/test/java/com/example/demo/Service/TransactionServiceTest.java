package com.example.demo.Service;

import com.example.demo.DTOs.Request.PixRequestDTO;
import com.example.demo.Entity.AccountEntity;
import com.example.demo.Entity.PixEntity;
import com.example.demo.Entity.TransactionEntity;
import com.example.demo.Entity.UserEntity;
import com.example.demo.Enums.AccountStatus;
import com.example.demo.Enums.BankBranchNumber;
import com.example.demo.Enums.TransactionType;
import com.example.demo.Repository.AccountRepository;
import com.example.demo.Repository.PixRepository;
import com.example.demo.Repository.TransactionRepository;
import com.example.demo.Repository.UserRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.authentication.TestingAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;

import java.math.BigDecimal;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
@ExtendWith(MockitoExtension.class)
class TransactionServiceTest {

   @InjectMocks
   private TransactionService transactionService;

   @Mock
   private TransactionRepository transactionRepository;
   @Mock
   private PixRepository pixRepository;
   @Mock
   private AccountRepository accountRepository;
   @Mock
   private UserRepository userRepository;



    @Test
    void pixTransaction() {
        UserEntity originUser = UserEntity.builder()
                .id(1L)
                .fullName("John Doe")
                .email("john.doe@example.com")
                .build();

        Authentication originAuth = new TestingAuthenticationToken("john.doe@example.com", "password", "ROLE_USER");
        SecurityContextHolder.getContext().setAuthentication(originAuth);



        UserEntity destinationUser = UserEntity.builder()
                .id(2L)
                .fullName("Jane Doe")
                .email("jane.doe@example.com")
                .build();



        AccountEntity originAccount= AccountEntity.builder()
                .id(1L)
                .bankBranch(BankBranchNumber.NUBANK)
                .balance(BigDecimal.valueOf(100.0))
                .accountStatus(AccountStatus.ACTIVE)
                .user(originUser)
                .build();



        AccountEntity destinationAccount = AccountEntity.builder()
                .id(2L)
                .bankBranch(BankBranchNumber.NUBANK)
                .balance(BigDecimal.valueOf(100.0))
                .accountStatus(AccountStatus.ACTIVE)
                .user(destinationUser)
                .build();



        Mockito.when(accountRepository.findById(1L)).thenReturn(java.util.Optional.of(originAccount));

        PixEntity pixKey = PixEntity.builder()
                .id(2L)
                .chavePix("jane.doe@example.com")
                .pixType(TransactionType.PIX)
                .account(destinationAccount)
                .build();
        Mockito.when(accountRepository.findById(1L)).thenReturn(Optional.of(originAccount));
        Mockito.when(pixRepository.findByChavePix("jane.doe@example.com")).thenReturn(pixKey);

        Mockito.when(accountRepository.save(originAccount)).thenReturn(originAccount);
        Mockito.when(accountRepository.save(destinationAccount)).thenReturn(destinationAccount);

        Mockito.when(transactionRepository.save(Mockito.any(TransactionEntity.class))).thenReturn(Mockito.mock(TransactionEntity.class));


        transactionService.pixTransaction(
                new PixRequestDTO("jane.doe@example.com"),
                1L,
                BigDecimal.valueOf(50.0)
        );

        assertEquals(BigDecimal.valueOf(50.0), originAccount.getBalance());
        assertEquals(BigDecimal.valueOf(150.0), destinationAccount.getBalance());









    }
}