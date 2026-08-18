package com.example.demo.Repository;

import com.example.demo.Entity.AccountEntity;
import com.example.demo.Enums.BankBranchNumber;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AccountRepository extends JpaRepository<AccountEntity, Long> {

    boolean existsByBankBranch(BankBranchNumber bankBranch);
}
