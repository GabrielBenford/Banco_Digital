package com.example.demo.Entity;

import com.example.demo.Enums.AccountStatus;
import com.example.demo.Enums.Status;
import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Table(name = "accounts", indexes = {
        @Index(name = "idx_bank_branch", columnList = "bank_branch")
})
public class AccountEntity {
    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Long id;

    @Column(name="bank_branch", nullable = false,unique = true)
    private int bankBranch;

    @Column(name="balance", precision = 10, scale = 2)
    private BigDecimal balance;

    @Column(name = "account_status", nullable = false)
    @Enumerated(EnumType.STRING)
    private AccountStatus accountStatus;

    @ManyToOne
    @JoinColumn(name = "user_id", nullable = false, updatable = false)
    private UserEntity user;

    @ManyToMany(cascade = CascadeType.PERSIST)
    @JoinTable(
        name = "account_pix",
        joinColumns = @JoinColumn(name = "account_id"),
        inverseJoinColumns = @JoinColumn(name = "pix_id")
    )
    private List<PixEntity> pixKeys = new ArrayList<>();
}
