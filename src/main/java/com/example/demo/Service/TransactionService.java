package com.example.demo.Service;
import com.example.demo.DTOs.Request.PixRequestDTO;
import com.example.demo.DTOs.Response.TransactionResponse;
import com.example.demo.Entity.AccountEntity;
import com.example.demo.Entity.PixEntity;
import com.example.demo.Entity.TransactionEntity;
import com.example.demo.Enums.AccountStatus;
import com.example.demo.Enums.Status;
import com.example.demo.Enums.TransactionType;
import com.example.demo.Exeption.BusinessException;
import com.example.demo.Exeption.InaceptablebleAccount;
import com.example.demo.Mapper.TransactionMapper;
import com.example.demo.Repository.AccountRepository;
import com.example.demo.Repository.PixRepository;
import com.example.demo.Repository.TransactionRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import java.math.BigDecimal;
import java.time.Instant;
import java.util.Objects;
import java.util.UUID;


@RequiredArgsConstructor
@Service
public class TransactionService {

    private final TransactionRepository transactionRepository;
    private final PixRepository pixRepository;
    private final AccountRepository accountRepository;

    @Transactional
    public TransactionResponse pixTransaction(PixRequestDTO pix, Long id, BigDecimal amount) {

        AccountEntity origin = accountRepository.findById(id).orElseThrow(() -> new BusinessException("Origin account not found"));

        String authenticatedEmail = Objects.requireNonNull(SecurityContextHolder.getContext()
                        .getAuthentication())
                        .getName();

        if (!origin.getUser().getEmail().equals(authenticatedEmail)) {
            throw new BusinessException("You cannot transfer from another user's account, you are not authorized to perform this action");
        }
        if (origin.getAccountStatus() != AccountStatus.ACTIVE) {
            throw new InaceptablebleAccount("Origin account is not active");
        }


        if (origin.getBalance().compareTo(amount) <= 0) {
            throw new BusinessException("Insufficient balance");
        }

        PixEntity pixEntity = pixRepository.findByChavePix(pix.chavePix());

        if (pixEntity == null) {
            throw new BusinessException("Pix key not found");
        }


        AccountEntity destination = pixEntity.getAccount();

        if (destination.getAccountStatus() != AccountStatus.ACTIVE) {
            throw new InaceptablebleAccount("Destination account is not active");
        }

        if(destination.getId().equals(origin.getId())){
            throw new BusinessException("Cannot transfer to the same account");
        }

        origin.setBalance(origin.getBalance().subtract(amount));
        destination.setBalance(destination.getBalance().add(amount));

        accountRepository.save(origin);
        accountRepository.save(destination);


        TransactionEntity transactionEntity= TransactionEntity.builder()
                .sourceAccount(origin)
                .destinationAccount(destination)
                .amount(amount)
                .status(Status.COMPLETED)
                .description(origin.getUser().getFullName() + " has sent " + amount + " dollars to account " + destination.getUser().getFullName())
                .transactionDate(Instant.now())
                .transactionType(TransactionType.PIX)
                .idempotencyKey(UUID.randomUUID().toString())
                .build();

        if(transactionRepository.existsByIdempotencyKey(transactionEntity.getIdempotencyKey())){
            throw new BusinessException("Duplicate transaction");
        }


        transactionRepository.save(transactionEntity);
       return TransactionMapper.toDTO(transactionEntity);
    }
}