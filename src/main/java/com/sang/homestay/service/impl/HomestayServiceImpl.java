package com.sang.homestay.service.impl;

import com.sang.homestay.entity.Homestay;
import com.sang.homestay.repository.HomestayRepository;
import com.sang.homestay.service.HomestayService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;

@Service
@RequiredArgsConstructor
public class HomestayServiceImpl implements HomestayService {

    private final HomestayRepository homestayRepository;

    @Override
    public List<Homestay> getFeaturedHomestays() {
        return homestayRepository.findTop4ByActiveTrueOrderByRatingAvgDesc();
    }

    @Override
    public Page<Homestay> searchHomestays(String keyword, String city, Pageable pageable) {
        return homestayRepository.searchHomestaysFiltered(keyword, city, null, null, null, pageable);
    }

    @Override
    public Page<Homestay> searchHomestaysFiltered(String keyword, String city, Long roomTypeId, BigDecimal minPrice, BigDecimal maxPrice, Pageable pageable) {
        return homestayRepository.searchHomestaysFiltered(keyword, city, roomTypeId, minPrice, maxPrice, pageable);
    }

    @Override
    public Homestay getHomestayBySlug(String slug) {
        return homestayRepository.findBySlug(slug)
                .orElseThrow(() -> new IllegalArgumentException("Không tìm thấy Homestay với slug: " + slug));
    }

    @Override
    public Homestay getHomestayById(Long id) {
        return homestayRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Không tìm thấy Homestay với ID: " + id));
    }

    @Override
    @Transactional
    public Homestay saveHomestay(Homestay homestay) {
        return homestayRepository.save(homestay);
    }

    @Override
    @Transactional
    public void deleteHomestay(Long id) {
        homestayRepository.deleteById(id);
    }

    @Override
    public List<Homestay> getAllHomestays() {
        return homestayRepository.findAll();
    }
}
