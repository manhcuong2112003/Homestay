package com.sang.homestay.controller;

import com.sang.homestay.service.FavoriteService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/wishlist")
@RequiredArgsConstructor
public class WishlistController {

    private final FavoriteService favoriteService;

    @GetMapping
    public String showWishlist(@AuthenticationPrincipal UserDetails userDetails, Model model) {
        model.addAttribute("favorites", favoriteService.getUserFavorites(userDetails.getUsername()));
        return "customer/wishlist";
    }

    @PostMapping("/toggle/{homestayId}")
    public String toggleFavorite(@PathVariable("homestayId") Long homestayId,
                                 @AuthenticationPrincipal UserDetails userDetails,
                                 @RequestHeader(value = "Referer", required = false) String referer,
                                 RedirectAttributes redirectAttributes) {
        favoriteService.toggleFavorite(userDetails.getUsername(), homestayId);
        redirectAttributes.addFlashAttribute("successMessage", "Đã cập nhật danh sách yêu thích!");
        return "redirect:" + (referer != null ? referer : "/wishlist");
    }
}
