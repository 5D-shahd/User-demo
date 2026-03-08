package com.sheen.userdemo.service;

import com.sheen.userdemo.exception.InvalidTokenException;
import com.sheen.userdemo.model.RefreshToken;
import com.sheen.userdemo.model.User;
import com.sheen.userdemo.repository.RefreshTokenRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.time.Instant;

@Service
@RequiredArgsConstructor
public class RefreshTokenService {
    private final RefreshTokenRepository refreshTokenRepository;

    @Value("${jwt.refresh.expiration}")
    private long refreshExpiration;

    public String create(User user, String tokenValue) {
        RefreshToken token = RefreshToken.create(user, tokenValue, refreshExpiration);

        refreshTokenRepository.save(token);

        return tokenValue;
    }

    public RefreshToken getValidTokenFromStorage(String token) {
        RefreshToken stored = refreshTokenRepository.findByToken(token)
                .orElseThrow(() -> new InvalidTokenException("Refresh Token not found!"));

        if (stored.getExpiredAt().isBefore(Instant.now())) {
            throw new InvalidTokenException("Refresh Token expired.");
        }
        return stored;
    }

    public void delete(RefreshToken token) {
        refreshTokenRepository.delete(token);
    }

    public void deleteAllByUser(User user) {
        refreshTokenRepository.deleteAllByUser(user);
    }

}
