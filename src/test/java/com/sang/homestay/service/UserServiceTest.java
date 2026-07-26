package com.sang.homestay.service;

import com.sang.homestay.dto.RegisterDTO;
import com.sang.homestay.entity.Role;
import com.sang.homestay.entity.User;
import com.sang.homestay.repository.RoleRepository;
import com.sang.homestay.repository.UserRepository;
import com.sang.homestay.service.impl.UserServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class UserServiceTest {

    @Mock
    private UserRepository userRepository;

    @Mock
    private RoleRepository roleRepository;

    @Mock
    private PasswordEncoder passwordEncoder;

    @Mock
    private EmailService emailService;

    @InjectMocks
    private UserServiceImpl userService;

    private RegisterDTO registerDTO;

    @BeforeEach
    void setUp() {
        registerDTO = new RegisterDTO();
        registerDTO.setUsername("testuser");
        registerDTO.setEmail("test@gmail.com");
        registerDTO.setFullName("Test User");
        registerDTO.setPassword("password123");
        registerDTO.setConfirmPassword("password123");
    }

    @Test
    @DisplayName("Đăng ký người dùng mới thành công")
    void testRegisterNewUser_Success() {
        when(userRepository.existsByUsername("testuser")).thenReturn(false);
        when(userRepository.existsByEmail("test@gmail.com")).thenReturn(false);
        when(roleRepository.findByName("ROLE_CUSTOMER")).thenReturn(Optional.of(new Role(2L, "ROLE_CUSTOMER")));
        when(passwordEncoder.encode("password123")).thenReturn("encodedPassword");

        User savedUser = User.builder()
                .id(1L)
                .username("testuser")
                .email("test@gmail.com")
                .fullName("Test User")
                .password("encodedPassword")
                .build();

        when(userRepository.save(any(User.class))).thenReturn(savedUser);

        User result = userService.registerNewUser(registerDTO);

        assertNotNull(result);
        assertEquals("testuser", result.getUsername());
        verify(userRepository, times(1)).save(any(User.class));
    }

    @Test
    @DisplayName("Đăng ký thất bại khi Username đã tồn tại")
    void testRegisterNewUser_DuplicateUsername() {
        when(userRepository.existsByUsername("testuser")).thenReturn(true);

        assertThrows(IllegalArgumentException.class, () -> userService.registerNewUser(registerDTO));
        verify(userRepository, never()).save(any(User.class));
    }
}
