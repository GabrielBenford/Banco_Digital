package com.example.demo.Repository;

import com.example.demo.Entity.TransactionEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TransactionRepository extends JpaRepository<TransactionEntity, Long> {
    boolean existsByIdempotencyKey(String idempotencyKey);
}
