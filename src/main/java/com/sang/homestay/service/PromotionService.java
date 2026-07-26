package com.sang.homestay.service;

import com.sang.homestay.entity.Promotion;

import java.util.List;

public interface PromotionService {
    List<Promotion> getAllPromotions();
    List<Promotion> getActivePromotions();
    List<Promotion> getValidPromotionsNow();
    Promotion getPromotionById(Long id);
    Promotion savePromotion(Promotion promotion);
    void deletePromotion(Long id);
    void togglePromotionStatus(Long id);
}
