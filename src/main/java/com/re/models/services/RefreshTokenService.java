package com.re.models.services;

import com.re.exceptions.HttpNotFoundException;
import com.re.exceptions.TokenRefreshException;
import com.re.models.entities.RefreshToken;
import com.re.models.entities.User;
import com.re.models.repositories.IUserRepository;
import com.re.models.repositories.RefreshTokenRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.util.Optional;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class RefreshTokenService {
    @Value("${jwt.expired.refresh:604800000}")
    private Long EXPIRED_REFRESH;

    private final RefreshTokenRepository refreshTokenRepository;
    private final IUserRepository userRepository;

    public RefreshToken createRefreshToken(Long userId) {
        RefreshToken refreshToken = new RefreshToken();

        User user = userRepository.findById(userId).orElseThrow(
                () -> new HttpNotFoundException("User not found with id: " + userId)
        );

        refreshToken.setUser(user);
        refreshToken.setExpiryDate(Instant.now().plusMillis(EXPIRED_REFRESH));
        refreshToken.setToken(UUID.randomUUID().toString());

        return refreshTokenRepository.save(refreshToken);
    }

    public RefreshToken verifyExpiration(RefreshToken token) {
        if (token.getExpiryDate().compareTo(Instant.now()) < 0) {
            refreshTokenRepository.delete(token);
            throw new TokenRefreshException("Refresh token was expired. Please make a new signin request");
        }
        return token;
    }

    @Transactional
    public int deleteByUserId(Long userId) {
        User user = userRepository.findById(userId).orElseThrow(
                () -> new HttpNotFoundException("User not found with id: " + userId)
        );
        return refreshTokenRepository.deleteByUser(user);
    }
}
