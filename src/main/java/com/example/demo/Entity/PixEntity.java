package com.example.demo.Entity;
import com.example.demo.Enums.PixType;
import com.example.demo.Enums.Status;
import com.example.demo.Enums.TransactionType;
import jakarta.persistence.*;
import lombok.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Table(name = "Pix", indexes = {
        @Index(name = "idx_chave_pix", columnList = "chave_pix")
})
public class PixEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "pix_type",nullable = false,unique = true)
    @Enumerated(EnumType.STRING)
    private PixType pixType;

    @Column(name = "chave_pix", nullable = false, unique = true)
    private String chavePix;

    @Column(name = "status", nullable = false)
    @Enumerated(EnumType.STRING)
    private Status status;

    @ManyToMany(mappedBy = "pixKeys")
    private List<AccountEntity> accounts = new ArrayList<>();


}
