package com.sang.homestay.entity;

import jakarta.persistence.*;
import lombok.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "users")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true, length = 50)
    private String username;

    @Column(nullable = false, unique = true, length = 100)
    private String email;

    @Column(nullable = false)
    private String password;

    @Column(name = "full_name", nullable = false, length = 100)
    private String fullName;

    @Column(length = 20)
    private String phone;

    @Column
    private String avatar;

    @Column(nullable = false)
    @Builder.Default
    private Boolean enabled = true;

    @Column(name = "reset_password_token", length = 10)
    private String resetPasswordToken;

    @Column(name = "reset_password_token_expiry")
    private LocalDateTime resetPasswordTokenExpiry;

    @Column(name = "oauth2_provider", length = 20)
    private String oauth2Provider;

    // Customer Loyalty & Membership Fields
    @Column(name = "loyalty_points")
    @Builder.Default
    private Integer loyaltyPoints = 0;

    @Column(name = "booking_count")
    @Builder.Default
    private Integer bookingCount = 0;

    @Column(name = "total_spent", precision = 15, scale = 2)
    @Builder.Default
    private BigDecimal totalSpent = BigDecimal.ZERO;

    @Column(name = "member_rank", length = 30)
    @Builder.Default
    private String memberRank = "MEMBER";

    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    @ManyToMany(fetch = FetchType.EAGER)
    @JoinTable(
        name = "user_roles",
        joinColumns = @JoinColumn(name = "user_id"),
        inverseJoinColumns = @JoinColumn(name = "role_id")
    )
    @Builder.Default
    private Set<Role> roles = new HashSet<>();

    @PrePersist
    protected void onCreate() {
        this.createdAt = LocalDateTime.now();
        this.updatedAt = LocalDateTime.now();
        if (this.loyaltyPoints == null) this.loyaltyPoints = 0;
        if (this.bookingCount == null) this.bookingCount = 0;
        if (this.totalSpent == null) this.totalSpent = BigDecimal.ZERO;
        if (this.memberRank == null) this.memberRank = "MEMBER";
    }

    @PreUpdate
    protected void onUpdate() {
        this.updatedAt = LocalDateTime.now();
    }

    public String getCalculatedRankCode() {
        int count = bookingCount != null ? bookingCount : 0;
        BigDecimal spent = totalSpent != null ? totalSpent : BigDecimal.ZERO;
        if (count < 5 && spent.compareTo(new BigDecimal(10000000)) < 0) {
            return "MEMBER";
        }
        if (spent.compareTo(new BigDecimal(50000000)) >= 0 || count >= 20) {
            return "DIAMOND";
        } else if (spent.compareTo(new BigDecimal(25000000)) >= 0 || count >= 10) {
            return "GOLD";
        } else {
            return "SILVER";
        }
    }

    public String getCalculatedRankTitle() {
        String code = getCalculatedRankCode();
        switch (code) {
            case "DIAMOND": return "Hội Viên Kim Cương 💎";
            case "GOLD": return "Hội Viên Vàng 👑";
            case "SILVER": return "Hội Viên Bạc 🥈";
            default: return "Thành Viên Mới ⭐";
        }
    }

    public boolean isVipQualified() {
        return !"MEMBER".equals(getCalculatedRankCode());
    }
}
