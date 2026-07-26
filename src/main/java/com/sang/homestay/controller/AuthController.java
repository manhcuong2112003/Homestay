package com.sang.homestay.controller;

import com.sang.homestay.dto.RegisterDTO;
import com.sang.homestay.service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequiredArgsConstructor
public class AuthController {

    private final UserService userService;

    @GetMapping("/login")
    public String showLoginForm(@RequestParam(value = "error", required = false) String error,
                                @RequestParam(value = "logout", required = false) String logout,
                                @RequestParam(value = "resetSuccess", required = false) String resetSuccess,
                                Model model) {
        if (error != null) {
            if ("access_denied".equals(error)) {
                model.addAttribute("errorMessage", "Bạn không có quyền truy cập trang Quản trị Admin. Vui lòng đăng nhập với tài khoản Quản trị viên (admin hoặc vincent_admin)!");
            } else {
                model.addAttribute("errorMessage", "Tên đăng nhập hoặc mật khẩu không chính xác!");
            }
        }
        if (logout != null) {
            model.addAttribute("successMessage", "Đã đăng xuất thành công!");
        }
        if (resetSuccess != null) {
            model.addAttribute("successMessage", "Mật khẩu mới 8 ký tự đã được gửi về email của bạn! Vui lòng đăng nhập.");
        }
        return "auth/login";
    }

    @GetMapping("/register")
    public String showRegisterForm(Model model) {
        model.addAttribute("registerDTO", new RegisterDTO());
        return "auth/register";
    }

    @PostMapping("/register")
    public String handleRegister(@Valid @ModelAttribute("registerDTO") RegisterDTO registerDTO,
                                 BindingResult bindingResult,
                                 RedirectAttributes redirectAttributes,
                                 Model model) {
        if (bindingResult.hasErrors()) {
            return "auth/register";
        }

        try {
            userService.registerNewUser(registerDTO);
            redirectAttributes.addFlashAttribute("successMessage", "Đăng ký tài khoản thành công! Email chào mừng đã được gửi tới email của bạn.");
            return "redirect:/login";
        } catch (IllegalArgumentException e) {
            model.addAttribute("errorMessage", e.getMessage());
            return "auth/register";
        }
    }

    @GetMapping("/forgot-password")
    public String showForgotPasswordForm() {
        return "auth/forgot-password";
    }

    @PostMapping("/forgot-password")
    public String handleForgotPassword(@RequestParam("email") String email, RedirectAttributes redirectAttributes, Model model) {
        try {
            userService.resetPasswordWithRandom8Char(email);
            redirectAttributes.addFlashAttribute("successMessage", "Mật khẩu mới gồm 8 ký tự ngẫu nhiên đã được cấp và gửi thành công tới email " + email + ". Vui lòng kiểm tra hộp thư!");
            return "redirect:/login";
        } catch (IllegalArgumentException e) {
            model.addAttribute("errorMessage", e.getMessage());
            return "auth/forgot-password";
        }
    }
}
