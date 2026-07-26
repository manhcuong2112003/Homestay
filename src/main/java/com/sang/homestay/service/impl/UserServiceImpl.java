package com.sang.homestay.service.impl;

import com.sang.homestay.dto.ChangePasswordDTO;
import com.sang.homestay.dto.RegisterDTO;
import com.sang.homestay.dto.UserProfileDTO;
import com.sang.homestay.entity.Role;
import com.sang.homestay.entity.User;
import com.sang.homestay.repository.RoleRepository;
import com.sang.homestay.repository.UserRepository;
import com.sang.homestay.service.EmailService;
import com.sang.homestay.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.Collections;
import java.util.List;
import java.util.Random;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final PasswordEncoder passwordEncoder;
    private final EmailService emailService;

    @Value("${app.upload.dir:src/main/resources/static/uploads}")
    private String uploadDir;

    @Override
    @Transactional
    public User registerNewUser(RegisterDTO dto) {
        if (userRepository.existsByUsername(dto.getUsername())) {
            throw new IllegalArgumentException("Username '" + dto.getUsername() + "' đã tồn tại trên hệ thống!");
        }
        if (userRepository.existsByEmail(dto.getEmail())) {
            throw new IllegalArgumentException("Email '" + dto.getEmail() + "' đã tồn tại trên hệ thống!");
        }
        if (!dto.getPassword().equals(dto.getConfirmPassword())) {
            throw new IllegalArgumentException("Mật khẩu xác nhận không khớp!");
        }

        Role customerRole = roleRepository.findByName("ROLE_CUSTOMER")
                .orElseGet(() -> roleRepository.save(Role.builder().name("ROLE_CUSTOMER").build()));

        User user = User.builder()
                .username(dto.getUsername())
                .email(dto.getEmail())
                .fullName(dto.getFullName())
                .phone(dto.getPhone())
                .password(passwordEncoder.encode(dto.getPassword()))
                .enabled(true)
                .oauth2Provider("LOCAL")
                .roles(Collections.singleton(customerRole))
                .avatar("/images/avatars/default-avatar.png")
                .build();

        User savedUser = userRepository.save(user);

        // Send Welcome Email to Customer
        emailService.sendWelcomeEmail(savedUser.getEmail(), savedUser.getFullName());

        // Send Notification Email to Admin vincent.hym.3@gmail.com
        emailService.sendAdminNotificationEmail(
                "Người dùng mới đăng ký tài khoản thành công",
                "<p>Có người dùng mới đăng ký trên hệ thống SANG Homestay:</p><ul>" +
                        "<li><b>Họ và tên:</b> " + savedUser.getFullName() + "</li>" +
                        "<li><b>Email:</b> " + savedUser.getEmail() + "</li>" +
                        "<li><b>Tên đăng nhập:</b> " + savedUser.getUsername() + "</li>" +
                        "<li><b>Số điện thoại:</b> " + savedUser.getPhone() + "</li>" +
                        "</ul>"
        );

        return savedUser;
    }

    @Override
    public User findByUsername(String username) {
        return userRepository.findByUsername(username)
                .orElseThrow(() -> new IllegalArgumentException("Không tìm thấy người dùng: " + username));
    }

    @Override
    public User findByEmail(String email) {
        return userRepository.findByEmail(email)
                .orElseThrow(() -> new IllegalArgumentException("Không tìm thấy người dùng với email: " + email));
    }

    @Override
    @Transactional
    public UserProfileDTO updateProfile(String username, UserProfileDTO profileDTO, MultipartFile avatarFile) {
        User user = findByUsername(username);
        user.setFullName(profileDTO.getFullName());
        user.setPhone(profileDTO.getPhone());
        user.setEmail(profileDTO.getEmail());

        if (avatarFile != null && !avatarFile.isEmpty()) {
            try {
                String fileName = UUID.randomUUID().toString() + "_" + avatarFile.getOriginalFilename();
                Path uploadPath = Paths.get(uploadDir, "avatars");
                if (!Files.exists(uploadPath)) {
                    Files.createDirectories(uploadPath);
                }
                Path filePath = uploadPath.resolve(fileName);
                Files.copy(avatarFile.getInputStream(), filePath, StandardCopyOption.REPLACE_EXISTING);
                user.setAvatar("/uploads/avatars/" + fileName);
            } catch (IOException e) {
                throw new RuntimeException("Lỗi lưu trữ file avatar!", e);
            }
        }

        User updated = userRepository.save(user);
        profileDTO.setId(updated.getId());
        profileDTO.setAvatar(updated.getAvatar());
        return profileDTO;
    }

    @Override
    @Transactional
    public void changePassword(String username, ChangePasswordDTO dto) {
        User user = findByUsername(username);

        if (!passwordEncoder.matches(dto.getCurrentPassword(), user.getPassword())) {
            throw new IllegalArgumentException("Mật khẩu hiện tại không chính xác!");
        }

        if (!dto.getNewPassword().equals(dto.getConfirmPassword())) {
            throw new IllegalArgumentException("Mật khẩu mới và mật khẩu xác nhận không trùng khớp!");
        }

        user.setPassword(passwordEncoder.encode(dto.getNewPassword()));
        userRepository.save(user);

        // Notify Admin of Password Change
        emailService.sendAdminNotificationEmail(
                "Người dùng đã thay đổi mật khẩu",
                "<p>Tài khoản sau đã thay đổi mật khẩu thành công:</p><ul>" +
                        "<li><b>Username:</b> " + user.getUsername() + "</li>" +
                        "<li><b>Email:</b> " + user.getEmail() + "</li>" +
                        "</ul>"
        );
    }

    @Override
    @Transactional
    public String requestRandomPassword(String username) {
        User user = findByUsername(username);
        String randomPassword = generateRandom8CharPassword();

        user.setPassword(passwordEncoder.encode(randomPassword));
        userRepository.save(user);

        // Send Email with new 8-character random password to User
        emailService.sendRandomPasswordEmail(user.getEmail(), user.getFullName(), randomPassword);

        // Notify Admin vincent.hym.3@gmail.com
        emailService.sendAdminNotificationEmail(
                "Người dùng đã đổi mật khẩu ngẫu nhiên 8 ký tự từ Hồ Sơ",
                "<p>Người dùng đã yêu cầu tạo mật khẩu ngẫu nhiên 8 ký tự từ Hồ sơ cá nhân:</p><ul>" +
                        "<li><b>Username:</b> " + user.getUsername() + "</li>" +
                        "<li><b>Email:</b> " + user.getEmail() + "</li>" +
                        "<li><b>Họ tên:</b> " + user.getFullName() + "</li>" +
                        "</ul>"
        );

        return randomPassword;
    }

    @Override
    @Transactional
    public void resetPasswordWithRandom8Char(String email) {
        User user = findByEmail(email);
        String randomPassword = generateRandom8CharPassword();

        user.setPassword(passwordEncoder.encode(randomPassword));
        user.setResetPasswordToken(null);
        user.setResetPasswordTokenExpiry(null);
        userRepository.save(user);

        // Send Email with new 8-character random password to User
        emailService.sendRandomPasswordEmail(user.getEmail(), user.getFullName(), randomPassword);

        // Notify Admin vincent.hym.3@gmail.com
        emailService.sendAdminNotificationEmail(
                "Quên mật khẩu - Đã cấp mật khẩu mới 8 ký tự về email",
                "<p>Khách hàng đã yêu cầu đặt lại mật khẩu từ trang Quên Mật Khẩu:</p><ul>" +
                        "<li><b>Username:</b> " + user.getUsername() + "</li>" +
                        "<li><b>Email:</b> " + user.getEmail() + "</li>" +
                        "<li><b>Họ tên:</b> " + user.getFullName() + "</li>" +
                        "</ul>"
        );
    }

    private String generateRandom8CharPassword() {
        String chars = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789";
        StringBuilder sb = new StringBuilder(8);
        Random random = new Random();
        for (int i = 0; i < 8; i++) {
            sb.append(chars.charAt(random.nextInt(chars.length())));
        }
        return sb.toString();
    }

    @Override
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    @Override
    public User getUserById(Long id) {
        return userRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Không tìm thấy user với ID: " + id));
    }

    @Override
    @Transactional
    public void toggleUserStatus(Long id) {
        User user = getUserById(id);
        user.setEnabled(!user.getEnabled());
        userRepository.save(user);
    }
}
