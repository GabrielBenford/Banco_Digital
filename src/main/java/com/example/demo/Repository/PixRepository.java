package com.example.demo.Repository;

import com.example.demo.Entity.PixEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PixRepository extends JpaRepository<PixEntity, Long> {

    PixEntity findByChavePix(String pixKey);
}
