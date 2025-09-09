package com.rohit.blog.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;
@Entity
@Table(name = "subscribers")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Subscriber {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(unique = true, nullable = false)
    @Email(message = "Invalid email format")
    @NotBlank(message = "Email is required")
    private String email;
    @Column(name = "subscribed_at")
    private LocalDateTime subscribedAt;
    @Column(name = "is_active")
    private Boolean isActive = true;
    @Column(name = "verification_token")
    private String verificationToken;
    @Column(name = "is_verified")
    private Boolean isVerified = false;
    @PrePersist
    protected void onCreate() {
        subscribedAt = LocalDateTime.now();
    }
}
