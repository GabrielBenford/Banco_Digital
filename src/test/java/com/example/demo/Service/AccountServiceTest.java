package com.example.demo.Service;

import com.example.demo.DTOs.Request.AccountRequestDTO;
import com.example.demo.Entity.AccountEntity;
import com.example.demo.Entity.UserEntity;
import com.example.demo.Enums.AccountStatus;
import com.example.demo.Enums.BankBranchNumber;
import com.example.demo.Exeption.BusinessException;
import com.example.demo.Repository.AccountRepository;
import com.example.demo.Repository.UserRepository;
import org.aspectj.lang.annotation.Before;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.authentication.TestingAuthenticationToken;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;

import java.math.BigDecimal;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
@ExtendWith(MockitoExtension.class)
class AccountServiceTest {



    @InjectMocks
    AccountService accountService;
    @Mock
    UserRepository userRepository;
    @Mock
    AccountRepository accountRepository;


    @Before("")
    public void setup(){
        UsernamePasswordAuthenticationToken authentication = new UsernamePasswordAuthenticationToken("testuser", null);
        SecurityContextHolder.getContext().setAuthentication(authentication);
    }


    @Test
    void findAccountByIdTest() {
        AccountEntity accountEntity=AccountEntity.builder()
                .id(1L)
                .bankBranch(BankBranchNumber.NUBANK)
                .balance(BigDecimal.valueOf(1000.0))
                .accountStatus(AccountStatus.ACTIVE)
                .build();
        Mockito.when(accountRepository.findById(1L)).thenReturn(Optional.of(accountEntity));
        accountService.findAccountById(1L);
        assertEquals(BankBranchNumber.NUBANK, accountEntity.getBankBranch());


    }

    @Test
    void createAccount() {
        UserEntity userEntity=UserEntity.builder()
                .id(1L)
                .fullName("Test User")
                .email("gabriel.loureiro@example.com")
                .build();
        Authentication auth = new TestingAuthenticationToken("gabriel.loureiro@example.com", "password", "ROLE_USER");
        SecurityContextHolder.getContext().setAuthentication(auth);

        Mockito.when(userRepository.findByEmail("gabriel.loureiro@example.com")).thenReturn(userEntity);



        AccountEntity accountEntity=AccountEntity.builder()
                .id(1L)
                .bankBranch(BankBranchNumber.NUBANK)
                .balance(BigDecimal.valueOf(1000.0))
                .accountStatus(AccountStatus.ACTIVE)
                .build();


        Mockito.when(accountRepository.save(Mockito.any(AccountEntity.class))).thenReturn(accountEntity);

        accountService.createAccount(new AccountRequestDTO(BankBranchNumber.NUBANK, BigDecimal.valueOf(1000.0), AccountStatus.ACTIVE));
        assertEquals(BankBranchNumber.NUBANK, accountEntity.getBankBranch());

    }

    @Test
    void createAccountInvalidBranch() {
        UserEntity userEntity=UserEntity.builder()
                .id(1L)
                .fullName("Test User")
                .email("gabriel.loureiro@example.com")
                .build();
        Authentication auth = new TestingAuthenticationToken("gabriel.loureiro@example.com", "password", "ROLE_USER");
        SecurityContextHolder.getContext().setAuthentication(auth);


        Mockito.when(userRepository.findByEmail("gabriel.loureiro@example.com")).thenReturn(userEntity);




        assertThrows(BusinessException.class, () -> {
            accountService.createAccount(new AccountRequestDTO(BankBranchNumber.NUBANK, BigDecimal.valueOf(-500), AccountStatus.ACTIVE));
        });
    }

    @Test
    void updateBankAccount() {
        AccountEntity accountEntity=AccountEntity.builder()
                .id(1L)
                .bankBranch(BankBranchNumber.NUBANK)
                .balance(BigDecimal.valueOf(1000.0))
                .accountStatus(AccountStatus.ACTIVE)
                .build();
        Mockito.when(accountRepository.findById(1L)).thenReturn(Optional.of(accountEntity));

        accountService.updateBankAccount(new AccountRequestDTO(BankBranchNumber.NUBANK, BigDecimal.valueOf(2000.0), AccountStatus.ACTIVE), 1L);
        assertEquals(BigDecimal.valueOf(2000.0), accountEntity.getBalance());
    }

    @Test
    void deleteBankAccount() {
        AccountEntity accountEntity=AccountEntity.builder()
                .id(1L)
                .bankBranch(BankBranchNumber.NUBANK)
                .balance(BigDecimal.valueOf(1000.0))
                .accountStatus(AccountStatus.ACTIVE)
                .build();
        Mockito.when(accountRepository.findById(1L)).thenReturn(Optional.of(accountEntity));

        accountService.deleteBankAccount(1L);
        Mockito.verify(accountRepository, Mockito.times(1)).deleteById(1L);
    }
}