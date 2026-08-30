package hr.algebra.FitBuddy.service;

import hr.algebra.FitBuddy.model.RefreshToken;
import hr.algebra.FitBuddy.repository.RefreshTokenRepository;
import hr.algebra.FitBuddy.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.util.Optional;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Transactional
public class RefreshTokenService {

    private final RefreshTokenRepository refreshTokenRepository;
    private final UserRepository userRepository;

    @Value("${jwt.refresh-token-expiration-ms}")
    private long refreshTokenExpirationMs;

    public RefreshToken createRefreshToken(String username) {
        refreshTokenRepository.findByUserUsername(username).ifPresent(token -> refreshTokenRepository.deleteByToken(token.getToken()));

        RefreshToken refreshToken = RefreshToken.builder()
                .user(userRepository.findByUsername(username)
                        .orElseThrow(() -> new IllegalArgumentException("User not found: " + username)))
                .token(UUID.randomUUID().toString())
                .expiryDate(Instant.now().plusMillis(refreshTokenExpirationMs))
                .build();

        return refreshTokenRepository.save(refreshToken);
    }

    public Optional<RefreshToken> findByToken(String token) {
        return refreshTokenRepository.findByToken(token);
    }

    public RefreshToken verifyExpiration(RefreshToken token) {
        if (token.getExpiryDate().isBefore(Instant.now())) {
            refreshTokenRepository.delete(token);
            throw new IllegalStateException("Refresh token expired. Please log in again.");
        }
        return token;
    }

    public void deleteByToken(String token) {
        refreshTokenRepository.deleteByToken(token);
    }
}