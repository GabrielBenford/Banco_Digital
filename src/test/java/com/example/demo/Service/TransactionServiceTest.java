package com.example.demo.Service;

import com.example.demo.DTOs.Request.PixRequestDTO;
import com.example.demo.DTOs.Response.TransactionResponse;
import com.example.demo.Entity.AccountEntity;
import com.example.demo.Entity.PixEntity;
import com.example.demo.Entity.TransactionEntity;
import com.example.demo.Entity.UserEntity;
import com.example.demo.Enums.AccountStatus;
import com.example.demo.Enums.BankBranchNumber;
import com.example.demo.Enums.Status;
import com.example.demo.Enums.TransactionType;
import com.example.demo.Exeption.BusinessException;
import com.example.demo.Exeption.ConflictException;
import com.example.demo.Repository.AccountRepository;
import com.example.demo.Repository.PixRepository;
import com.example.demo.Repository.TransactionRepository;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.security.authentication.TestingAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;

import java.math.BigDecimal;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

@ExtendWith(MockitoExtension.class)
class TransactionServiceTest {

    private static final String KEY = "3f6c1b2a-8d4e-4c7a-9b1f-0e2d5a6c7b8d";
    private static final String PIX_KEY = "jane.doe@example.com";

    @InjectMocks
    private TransactionService transactionService;

    @Mock
    private TransactionRepository transactionRepository;
    @Mock
    private PixRepository pixRepository;
    @Mock
    private AccountRepository accountRepository;

    private AccountEntity originAccount;
    private AccountEntity destinationAccount;

    @BeforeEach
    void setUp() {
        UserEntity originUser = UserEntity.builder()
                .id(1L)
                .fullName("John Doe")
                .email("john.doe@example.com")
                .build();

        UserEntity destinationUser = UserEntity.builder()
                .id(2L)
                .fullName("Jane Doe")
                .email(PIX_KEY)
                .build();

        originAccount = AccountEntity.builder()
                .id(1L)
                .bankBranch(BankBranchNumber.NUBANK)
                .balance(BigDecimal.valueOf(100.0))
                .accountStatus(AccountStatus.ACTIVE)
                .user(originUser)
                .build();

        destinationAccount = AccountEntity.builder()
                .id(2L)
                .bankBranch(BankBranchNumber.NUBANK)
                .balance(BigDecimal.valueOf(100.0))
                .accountStatus(AccountStatus.ACTIVE)
                .user(destinationUser)
                .build();

        SecurityContextHolder.getContext().setAuthentication(
                new TestingAuthenticationToken("john.doe@example.com", "password", "ROLE_USER"));
    }

    @AfterEach
    void tearDown() {
        SecurityContextHolder.clearContext();
    }

    private void mockValidTransfer() {
        PixEntity pixKey = PixEntity.builder()
                .id(2L)
                .chavePix(PIX_KEY)
                .pixType(TransactionType.PIX)
                .account(destinationAccount)
                .build();
        Mockito.when(accountRepository.findById(1L)).thenReturn(Optional.of(originAccount));
        Mockito.when(transactionRepository.findByIdempotencyKey(KEY)).thenReturn(Optional.empty());
        Mockito.when(pixRepository.findByChavePix(PIX_KEY)).thenReturn(pixKey);
    }

    @Test
    void pixTransaction() {
        mockValidTransfer();

        transactionService.pixTransaction(new PixRequestDTO(PIX_KEY), 1L, BigDecimal.valueOf(50.0), KEY);

        assertEquals(BigDecimal.valueOf(50.0), originAccount.getBalance());
        assertEquals(BigDecimal.valueOf(150.0), destinationAccount.getBalance());
        Mockito.verify(transactionRepository).saveAndFlush(Mockito.argThat(t -> KEY.equals(t.getIdempotencyKey())));
    }

    @Test
    void shouldAllowTransferOfExactBalance() {
        mockValidTransfer();

        transactionService.pixTransaction(new PixRequestDTO(PIX_KEY), 1L, BigDecimal.valueOf(100.0), KEY);

        assertEquals(0, originAccount.getBalance().compareTo(BigDecimal.ZERO));
        assertEquals(0, destinationAccount.getBalance().compareTo(BigDecimal.valueOf(200.0)));
    }

    @Test
    void shouldRejectTransferAboveBalance() {
        Mockito.when(accountRepository.findById(1L)).thenReturn(Optional.of(originAccount));
        Mockito.when(transactionRepository.findByIdempotencyKey(KEY)).thenReturn(Optional.empty());

        assertThrows(BusinessException.class, () ->
                transactionService.pixTransaction(new PixRequestDTO(PIX_KEY), 1L, BigDecimal.valueOf(100.01), KEY));

        assertEquals(BigDecimal.valueOf(100.0), originAccount.getBalance());
    }

    @Test
    void shouldReturnPreviousReceiptWhenSameKeyIsSentAgain() {
        TransactionEntity previous = TransactionEntity.builder()
                .sourceAccount(originAccount)
                .destinationAccount(destinationAccount)
                .amount(BigDecimal.valueOf(50.0))
                .status(Status.COMPLETED)
                .description("John Doe has sent 50.0 dollars to account Jane Doe")
                .idempotencyKey(KEY)
                .build();
        Mockito.when(accountRepository.findById(1L)).thenReturn(Optional.of(originAccount));
        Mockito.when(transactionRepository.findByIdempotencyKey(KEY)).thenReturn(Optional.of(previous));

        TransactionResponse response =
                transactionService.pixTransaction(new PixRequestDTO(PIX_KEY), 1L, BigDecimal.valueOf(50.0), KEY);

        assertEquals(previous.getDescription(), response.description());
        assertEquals(BigDecimal.valueOf(100.0), originAccount.getBalance());
        Mockito.verify(accountRepository, Mockito.never()).save(Mockito.any());
        Mockito.verify(transactionRepository, Mockito.never()).saveAndFlush(Mockito.any());
    }

    @Test
    void shouldRejectSameKeyWithDifferentAmount() {
        TransactionEntity previous = TransactionEntity.builder()
                .sourceAccount(originAccount)
                .amount(BigDecimal.valueOf(50.0))
                .idempotencyKey(KEY)
                .build();
        Mockito.when(accountRepository.findById(1L)).thenReturn(Optional.of(originAccount));
        Mockito.when(transactionRepository.findByIdempotencyKey(KEY)).thenReturn(Optional.of(previous));

        assertThrows(ConflictException.class, () ->
                transactionService.pixTransaction(new PixRequestDTO(PIX_KEY), 1L, BigDecimal.valueOf(80.0), KEY));

        assertEquals(BigDecimal.valueOf(100.0), originAccount.getBalance());
    }

    @Test
    void shouldNotDebitWhenConcurrentRequestUsedTheSameKey() {
        mockValidTransfer();
        Mockito.when(transactionRepository.saveAndFlush(Mockito.any(TransactionEntity.class)))
                .thenThrow(new DataIntegrityViolationException("duplicate key idempotency_key"));

        assertThrows(ConflictException.class, () ->
                transactionService.pixTransaction(new PixRequestDTO(PIX_KEY), 1L, BigDecimal.valueOf(50.0), KEY));

        assertEquals(BigDecimal.valueOf(100.0), originAccount.getBalance());
        assertEquals(BigDecimal.valueOf(100.0), destinationAccount.getBalance());
        Mockito.verify(accountRepository, Mockito.never()).save(Mockito.any());
    }

    @Test
    void shouldRejectMissingIdempotencyKey() {
        assertThrows(BusinessException.class, () ->
                transactionService.pixTransaction(new PixRequestDTO(PIX_KEY), 1L, BigDecimal.valueOf(50.0), " "));
    }

    @Test
    void shouldRejectZeroOrNegativeAmount() {
        assertThrows(BusinessException.class, () ->
                transactionService.pixTransaction(new PixRequestDTO(PIX_KEY), 1L, BigDecimal.valueOf(-10), KEY));
        assertThrows(BusinessException.class, () ->
                transactionService.pixTransaction(new PixRequestDTO(PIX_KEY), 1L, BigDecimal.ZERO, KEY));
    }
}
