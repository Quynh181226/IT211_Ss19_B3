package com.example.ex3.controller;

import com.example.ex3.dto.LogoutRequest;
import com.example.ex3.dto.RefreshTokenResponse;
import com.example.ex3.service.RefreshTokenService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final RefreshTokenService refreshTokenService;

    // Gia lap login de tao refresh token
    @PostMapping("/login")
    public ResponseEntity<RefreshTokenResponse> login(
            @RequestParam Long userId,
            @RequestParam(required = false) String deviceId
    ) {
        return ResponseEntity.ok(
                refreshTokenService.createRefreshToken(
                        userId,
                        deviceId
                )
        );
    }

    // Dang xuat thiet bi hien tai
    @PostMapping("/logout")
    public ResponseEntity<String> logout(
            @RequestBody LogoutRequest request
    ) {
        refreshTokenService.logoutCurrentDevice(
                request.getUserId(),
                request.getDeviceId()
        );

        return ResponseEntity.ok(
                "Dang xuat thiet bi hien tai thanh cong"
        );
    }

    // Dang xuat tat ca thiet bi
    @PostMapping("/logoutAllDevices")
    public ResponseEntity<String> logoutAllDevices(
            @RequestParam Long userId
    ) {
        refreshTokenService.logoutAllDevices(userId);

        return ResponseEntity.ok(
                "Dang xuat tat ca thiet bi thanh cong"
        );
    }

    // Goi thu cong de demo don dep token het han
    @DeleteMapping("/refresh-tokens/expired")
    public ResponseEntity<String> deleteExpiredTokens() {
        refreshTokenService.deleteExpiredTokens();

        return ResponseEntity.ok(
                "Da don dep cac refresh token het han"
        );
    }
}