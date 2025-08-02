package com.example.green_map.security.service;


import com.example.green_map.security.entity.RevokedToken;
import com.example.green_map.security.repository.RevokedTokenRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;


import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class TokenBlacklistService {

    private final RevokedTokenRepository revokedTokenRepository;

    public void revokeToken(String token) {
        if (!revokedTokenRepository.existsByToken(token)) {
            revokedTokenRepository.save(
                    RevokedToken.builder()
                            .token(token)
                            .revokedAt(LocalDateTime.now())
                            .build()
            );
        }
    }

    public boolean isTokenRevoked(String token) {
        return revokedTokenRepository.existsByToken(token);
    }
}
