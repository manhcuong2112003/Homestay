package com.sang.homestay.controller;

import com.sang.homestay.dto.ChangePasswordDTO;
import com.sang.homestay.dto.UserProfileDTO;
import com.sang.homestay.entity.User;
import com.sang.homestay.service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/profile")
@RequiredArgsConstructor
public class ProfileController {

    private final UserService userService;

    @GetMapping
    public String showProfilePage(@AuthenticationPrincipal UserDetails userDetails, Model model) {
        User user = userService.findByUsername(userDetails.getUsername());
        
        UserProfileDTO profileDTO = new UserProfileDTO();
        profileDTO.setId(user.getId());
        profileDTO.setUsername(user.getUsername());
        profileDTO.setEmail(user.getEmail());
        profileDTO.setFullName(user.getFullName());
        profileDTO.setPhone(user.getPhone());
        profileDTO.setAvatar(user.getAvatar());

        model.addAttribute("user", user);
        model.addAttribute("userProfile", profileDTO);
        model.addAttribute("changePasswordDTO", new ChangePasswordDTO());
        return "customer/profile";
    }

    @PostMapping("/update")
    public String updateProfile(@AuthenticationPrincipal UserDetails userDetails,
                                @Valid @ModelAttribute("userProfile") UserProfileDTO profileDTO,
                                BindingResult bindingResult,
                                @RequestParam(value = "avatarFile", required = false) MultipartFile avatarFile,
                                RedirectAttributes redirectAttributes,
                                Model model) {
        if (bindingResult.hasErrors()) {
            model.addAttribute("changePasswordDTO", new ChangePasswordDTO());
            return "customer/profile";
        }

        try {
            userService.updateProfile(userDetails.getUsername(), profileDTO, avatarFile);
            redirectAttributes.addFlashAttribute("successMessage", "Cập nhật hồ sơ thành công!");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("errorMessage", e.getMessage());
        }
        return "redirect:/profile";
    }

    @PostMapping("/change-password")
    public String changePassword(@AuthenticationPrincipal UserDetails userDetails,
                                 RedirectAttributes redirectAttributes) {
        try {
            User user = userService.findByUsername(userDetails.getUsername());
            userService.requestRandomPassword(userDetails.getUsername());
            redirectAttributes.addFlashAttribute("successMessage", "Mật khẩu mới gồm 8 ký tự ngẫu nhiên đã được tạo và gửi thành công tới email (" + user.getEmail() + "). Vui lòng kiểm tra hộp thư!");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("errorMessage", "Không thể tạo mật khẩu ngẫu nhiên: " + e.getMessage());
        }
        return "redirect:/profile";
    }
}
