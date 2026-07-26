package com.sang.homestay.repository;

import com.sang.homestay.entity.Promotion;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Repository
public interface PromotionRepository extends JpaRepository<Promotion, Long> {
    Optional<Promotion> findByCode(String code);
    List<Promotion> findByActiveTrueOrderByCreatedAtDesc();

    @Query("SELECT p FROM Promotion p WHERE p.active = true AND (p.startDate IS NULL OR p.startDate <= :today) AND (p.endDate IS NULL OR p.endDate >= :today) ORDER BY p.createdAt DESC")
    List<Promotion> findValidPromotionsNow(LocalDate today);

    @Query("SELECT p FROM Promotion p WHERE p.active = true AND (p.startDate IS NULL OR p.startDate <= :today) AND (p.endDate IS NULL OR p.endDate >= :today) AND (p.targetAudience IS NULL OR p.targetAudience = 'ALL') ORDER BY p.createdAt DESC")
    List<Promotion> findValidPublicPromotionsNow(LocalDate today);
}
