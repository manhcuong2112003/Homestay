package com.sang.homestay.security;

import com.sang.homestay.entity.Role;
import com.sang.homestay.entity.User;
import com.sang.homestay.repository.RoleRepository;
import com.sang.homestay.repository.UserRepository;
import com.sang.homestay.service.EmailService;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.security.web.authentication.SimpleUrlAuthenticationSuccessHandler;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.util.HashSet;
import java.util.Set;
import java.util.UUID;

@Component
@RequiredArgsConstructor
public class OAuth2SuccessHandler extends SimpleUrlAuthenticationSuccessHandler {

    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final PasswordEncoder passwordEncoder;
    private final EmailService emailService;
    private final CustomUserDetailsService userDetailsService;

    @Override
    public void onAuthenticationSuccess(HttpServletRequest request, HttpServletResponse response, Authentication authentication) throws IOException, ServletException {
        OAuth2User oAuth2User = (OAuth2User) authentication.getPrincipal();
        String email = oAuth2User.getAttribute("email");
        String name = oAuth2User.getAttribute("name");
        String picture = oAuth2User.getAttribute("picture");

        if (email == null) {
            response.sendRedirect("/login?error=oauth2_no_email");
            return;
        }

        User user = userRepository.findByEmail(email).orElse(null);

        Role customerRole = roleRepository.findByName("ROLE_CUSTOMER")
                .orElseGet(() -> roleRepository.save(Role.builder().name("ROLE_CUSTOMER").build()));
        Role adminRole = roleRepository.findByName("ROLE_ADMIN")
                .orElseGet(() -> roleRepository.save(Role.builder().name("ROLE_ADMIN").build()));

        if (user == null) {
            Set<Role> roles = new HashSet<>();
            roles.add(customerRole);

            // If Admin email, assign ROLE_ADMIN as well
            if (email.equalsIgnoreCase("vincent.hym.3@gmail.com") || email.startsWith("admin")) {
                roles.add(adminRole);
            }

            String username = email.split("@")[0] + "_" + UUID.randomUUID().toString().substring(0, 4);
            user = User.builder()
                    .username(username)
                    .email(email)
                    .password(passwordEncoder.encode(UUID.randomUUID().toString()))
                    .fullName(name != null ? name : "Google User")
                    .avatar(picture != null ? picture : "/images/avatars/user1.png")
                    .enabled(true)
                    .oauth2Provider("GOOGLE")
                    .roles(roles)
                    .build();
            userRepository.save(user);

            // Send Welcome Email
            emailService.sendWelcomeEmail(email, user.getFullName());

            // Send Admin Notification Email
            emailService.sendAdminNotificationEmail(
                    "Người dùng mới đăng ký qua Google OAuth2",
                    "<p>Tài khoản mới đã đăng ký qua Google:</p><ul>" +
                            "<li><b>Họ tên:</b> " + user.getFullName() + "</li>" +
                            "<li><b>Email:</b> " + user.getEmail() + "</li>" +
                            "<li><b>Username:</b> " + user.getUsername() + "</li>" +
                            "</ul>"
            );
        } else {
            // Ensure Admin role for vincent.hym.3@gmail.com
            if (email.equalsIgnoreCase("vincent.hym.3@gmail.com") && !user.getRoles().contains(adminRole)) {
                Set<Role> roles = user.getRoles();
                roles.add(adminRole);
                user.setRoles(roles);
                userRepository.save(user);
            }
        }

        var userDetails = userDetailsService.loadUserByUsername(user.getUsername());
        var newAuth = new UsernamePasswordAuthenticationToken(userDetails, null, userDetails.getAuthorities());
        SecurityContextHolder.getContext().setAuthentication(newAuth);

        Role staffRole = roleRepository.findByName("ROLE_STAFF")
                .orElseGet(() -> roleRepository.save(Role.builder().name("ROLE_STAFF").build()));

        // Redirect Admin and Staff users to /admin, Customers to /
        if (user.getRoles().contains(adminRole) || user.getRoles().contains(staffRole)) {
            setDefaultTargetUrl("/admin");
        } else {
            setDefaultTargetUrl("/");
        }
        super.onAuthenticationSuccess(request, response, authentication);
    }
}
