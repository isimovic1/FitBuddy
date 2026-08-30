package hr.algebra.FitBuddy.repository;

import hr.algebra.FitBuddy.model.RefreshToken;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface RefreshTokenRepository extends JpaRepository<RefreshToken, Long> {

    Optional<RefreshToken> findByToken(String token);

    void deleteByToken(String token);
    
    Optional<RefreshToken> findByUserUsername(String username);
}
