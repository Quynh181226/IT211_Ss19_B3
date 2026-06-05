package com.example.ex3.service;

import com.example.ex3.dto.RefreshTokenResponse;
import com.example.ex3.entity.RefreshToken;
import com.example.ex3.repository.RefreshTokenRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class RefreshTokenService {

    private final RefreshTokenRepository refreshTokenRepository;

    // Refresh Token song 7 ngay
    private static final long REFRESH_TOKEN_DURATION_MS =
            7 * 24 * 60 * 60 * 1000L;

    // Tao Refresh Token va gan deviceId
    public RefreshTokenResponse createRefreshToken(
            Long userId,
            String deviceId
    ) {
        if (deviceId == null || deviceId.isBlank()) {
            deviceId = UUID.randomUUID().toString();
        }

        RefreshToken refreshToken = RefreshToken.builder()
                .userId(userId)
                .deviceId(deviceId)
                .token(UUID.randomUUID().toString())
                .expiryDate(
                        Instant.now().plusMillis(
                                REFRESH_TOKEN_DURATION_MS
                        )
                )
                .build();

        RefreshToken savedToken =
                refreshTokenRepository.save(refreshToken);

        return new RefreshTokenResponse(
                savedToken.getToken(),
                savedToken.getDeviceId()
        );
    }

    // Dang xuat thiet bi hien tai
    @Transactional
    public void logoutCurrentDevice(
            Long userId,
            String deviceId
    ) {
        refreshTokenRepository.deleteByUserIdAndDeviceId(
                userId,
                deviceId
        );
    }

    // Dang xuat tat ca thiet bi
    @Transactional
    public void logoutAllDevices(Long userId) {
        refreshTokenRepository.deleteByUserId(userId);
    }

    // Don dep token da het han
    @Transactional
    public void deleteExpiredTokens() {
        refreshTokenRepository.deleteByExpiryDateBefore(
                Instant.now()
        );
    }
}