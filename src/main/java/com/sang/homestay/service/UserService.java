package com.sang.homestay.service;

import com.sang.homestay.dto.ChangePasswordDTO;
import com.sang.homestay.dto.RegisterDTO;
import com.sang.homestay.dto.UserProfileDTO;
import com.sang.homestay.entity.User;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

public interface UserService {
    User registerNewUser(RegisterDTO registerDTO);
    User findByUsername(String username);
    User findByEmail(String email);
    UserProfileDTO updateProfile(String username, UserProfileDTO profileDTO, MultipartFile avatarFile);
    void changePassword(String username, ChangePasswordDTO changePasswordDTO);
    String requestRandomPassword(String username);
    void resetPasswordWithRandom8Char(String email);
    List<User> getAllUsers();
    User getUserById(Long id);
    void toggleUserStatus(Long id);
}
