package com.sang.homestay.controller;

import com.sang.homestay.repository.BannerRepository;
import com.sang.homestay.service.HomestayService;
import com.sang.homestay.service.PromotionService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
@RequiredArgsConstructor
public class HomeController {

    private final HomestayService homestayService;
    private final BannerRepository bannerRepository;
    private final PromotionService promotionService;

    @GetMapping("/")
    public String index(Model model) {
        model.addAttribute("banners", bannerRepository.findByActiveTrueOrderByDisplayOrderAsc());
        model.addAttribute("featuredHomestays", homestayService.getFeaturedHomestays());
        model.addAttribute("promotions", promotionService.getValidPromotionsNow());
        return "index";
    }

    @GetMapping("/about")
    public String about() {
        return "about";
    }

    @GetMapping("/promotions")
    public String promotions(Model model) {
        model.addAttribute("promotions", promotionService.getValidPromotionsNow());
        return "customer/promotions";
    }
}
