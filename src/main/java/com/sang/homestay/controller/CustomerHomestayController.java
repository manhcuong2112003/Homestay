package com.sang.homestay.controller;

import com.sang.homestay.entity.Homestay;
import com.sang.homestay.repository.RoomTypeRepository;
import com.sang.homestay.service.FavoriteService;
import com.sang.homestay.service.HomestayService;
import com.sang.homestay.service.ReviewService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;

@Controller
@RequestMapping("/homestays")
@RequiredArgsConstructor
public class CustomerHomestayController {

    private final HomestayService homestayService;
    private final ReviewService reviewService;
    private final FavoriteService favoriteService;
    private final RoomTypeRepository roomTypeRepository;
    private final com.sang.homestay.repository.PromotionRepository promotionRepository;
    private final com.sang.homestay.repository.UserRepository userRepository;

    @GetMapping
    public String listHomestays(@RequestParam(value = "keyword", required = false) String keyword,
                                @RequestParam(value = "city", required = false) String city,
                                @RequestParam(value = "roomTypeId", required = false) Long roomTypeId,
                                @RequestParam(value = "priceRange", required = false) String priceRange,
                                @RequestParam(value = "page", defaultValue = "0") int page,
                                Model model) {
        
        String cleanKeyword = (keyword != null && !keyword.isBlank()) ? keyword.trim() : null;
        String cleanCity = (city != null && !city.isBlank()) ? city.trim() : null;

        BigDecimal minPrice = null;
        BigDecimal maxPrice = null;
        if ("under2".equalsIgnoreCase(priceRange)) {
            maxPrice = new BigDecimal(2000000);
        } else if ("2to5".equalsIgnoreCase(priceRange)) {
            minPrice = new BigDecimal(2000000);
            maxPrice = new BigDecimal(5000000);
        } else if ("over5".equalsIgnoreCase(priceRange)) {
            minPrice = new BigDecimal(5000000);
        }

        Pageable pageable = PageRequest.of(page, 9, Sort.by(Sort.Direction.DESC, "ratingAvg"));
        Page<Homestay> homestayPage = homestayService.searchHomestaysFiltered(cleanKeyword, cleanCity, roomTypeId, minPrice, maxPrice, pageable);

        model.addAttribute("homestays", homestayPage.getContent());
        model.addAttribute("roomTypes", roomTypeRepository.findAll());
        model.addAttribute("currentPage", page);
        model.addAttribute("totalPages", homestayPage.getTotalPages());
        model.addAttribute("keyword", keyword != null ? keyword : "");
        model.addAttribute("city", city != null ? city : "");
        model.addAttribute("roomTypeId", roomTypeId);
        model.addAttribute("priceRange", priceRange != null ? priceRange : "");
        return "customer/homestays";
    }

    @GetMapping("/{slug}")
    public String homestayDetail(@PathVariable("slug") String slug,
                                 @AuthenticationPrincipal UserDetails userDetails,
                                 Model model) {
        Homestay homestay = homestayService.getHomestayBySlug(slug);
        model.addAttribute("homestay", homestay);
        model.addAttribute("reviews", reviewService.getReviewsByHomestayId(homestay.getId()));

        boolean isFav = false;
        boolean isVip = false;
        if (userDetails != null) {
            isFav = favoriteService.isFavorite(userDetails.getUsername(), homestay.getId());
            com.sang.homestay.entity.User currentUser = userRepository.findByUsername(userDetails.getUsername()).orElse(null);
            if (currentUser != null && currentUser.isVipQualified()) {
                isVip = true;
            }
        }
        model.addAttribute("isFavorite", isFav);
        model.addAttribute("isVipUser", isVip);

        if (isVip) {
            model.addAttribute("promotions", promotionRepository.findValidPromotionsNow(java.time.LocalDate.now()));
        } else {
            model.addAttribute("promotions", promotionRepository.findValidPublicPromotionsNow(java.time.LocalDate.now()));
        }

        return "customer/homestay-detail";
    }
}
