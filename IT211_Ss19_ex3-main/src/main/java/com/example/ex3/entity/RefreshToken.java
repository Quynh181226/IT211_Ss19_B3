package com.example.ex3.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.Instant;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class RefreshToken {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Long userId;
    // Gia tri refresh token
    @Column(nullable = false, unique = true)
    private String token;
    // Dinh danh thiet bi hoac phien dang nhap
    @Column(nullable = false)
    private String deviceId;
    // Thoi gian het han refresh token
    @Column(nullable = false)
    private Instant expiryDate;
}