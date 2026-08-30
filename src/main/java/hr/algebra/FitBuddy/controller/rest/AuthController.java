package hr.algebra.FitBuddy.controller.rest;

import hr.algebra.FitBuddy.dto.AuthRequestDTO;
import hr.algebra.FitBuddy.dto.JwtResponseDTO;
import hr.algebra.FitBuddy.dto.RefreshTokenRequestDTO;
import hr.algebra.FitBuddy.model.RefreshToken;
import hr.algebra.FitBuddy.service.JwtService;
import hr.algebra.FitBuddy.service.RefreshTokenService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;
    private final RefreshTokenService refreshTokenService;

    @PostMapping("/login")
    public ResponseEntity<JwtResponseDTO> login(@RequestBody AuthRequestDTO request) {
        Authentication authentication = authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(request.getUsername(), request.getPassword()));

        String accessToken = jwtService.generateAccessToken(authentication.getName());
        RefreshToken refreshToken = refreshTokenService.createRefreshToken(authentication.getName());

        return ResponseEntity.ok(new JwtResponseDTO(accessToken, refreshToken.getToken()));
    }

    @PostMapping("/refresh")
    public ResponseEntity<JwtResponseDTO> refresh(@RequestBody RefreshTokenRequestDTO request) {
        return refreshTokenService.findByToken(request.getRefreshToken())
                .map(refreshTokenService::verifyExpiration)
                .map(token -> {
                    String accessToken = jwtService.generateAccessToken(token.getUser().getUsername());
                    return ResponseEntity.ok(new JwtResponseDTO(accessToken, token.getToken()));
                })
                .orElseThrow(() -> new IllegalArgumentException("Invalid refresh token"));
    }
}
