package com.sang.homestay.service;

import com.sang.homestay.entity.Homestay;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.math.BigDecimal;
import java.util.List;

public interface HomestayService {
    List<Homestay> getFeaturedHomestays();
    Page<Homestay> searchHomestays(String keyword, String city, Pageable pageable);
    Page<Homestay> searchHomestaysFiltered(String keyword, String city, Long roomTypeId, BigDecimal minPrice, BigDecimal maxPrice, Pageable pageable);
    Homestay getHomestayBySlug(String slug);
    Homestay getHomestayById(Long id);
    Homestay saveHomestay(Homestay homestay);
    void deleteHomestay(Long id);
    List<Homestay> getAllHomestays();
}
