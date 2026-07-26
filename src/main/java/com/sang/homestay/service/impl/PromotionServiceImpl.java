package com.sang.homestay.service.impl;

import com.sang.homestay.entity.Promotion;
import com.sang.homestay.repository.PromotionRepository;
import com.sang.homestay.service.PromotionService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class PromotionServiceImpl implements PromotionService {

    private final PromotionRepository promotionRepository;

    @Override
    public List<Promotion> getAllPromotions() {
        return promotionRepository.findAll();
    }

    @Override
    public List<Promotion> getActivePromotions() {
        return promotionRepository.findByActiveTrueOrderByCreatedAtDesc();
    }

    @Override
    public List<Promotion> getValidPromotionsNow() {
        return promotionRepository.findValidPromotionsNow(LocalDate.now());
    }

    @Override
    public Promotion getPromotionById(Long id) {
        return promotionRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Không tìm thấy chương trình khuyến mãi ID: " + id));
    }

    @Override
    @Transactional
    public Promotion savePromotion(Promotion promotion) {
        if (promotion.getCode() != null) {
            promotion.setCode(promotion.getCode().trim().toUpperCase());
        }
        return promotionRepository.save(promotion);
    }

    @Override
    @Transactional
    public void deletePromotion(Long id) {
        promotionRepository.deleteById(id);
    }

    @Override
    @Transactional
    public void togglePromotionStatus(Long id) {
        Promotion promotion = getPromotionById(id);
        promotion.setActive(!promotion.isActive());
        promotionRepository.save(promotion);
    }
}
