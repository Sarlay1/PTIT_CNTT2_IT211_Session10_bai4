package com.example.session10_bai4.repository;

import com.example.session10_bai4.entity.Promotion;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface PromotionRepository
        extends JpaRepository<Promotion, Long> {

    Optional<Promotion> findByCode(String code);
}