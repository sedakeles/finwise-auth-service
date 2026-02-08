package com.finwise.authservice.service;

import com.finwise.authservice.domain.User;
import com.finwise.authservice.dto.AuthResponse;
import com.finwise.authservice.dto.LoginRequest;
import com.finwise.authservice.dto.RegisterRequest;
import com.finwise.authservice.repository.UserRepository;
import com.finwise.authservice.security.JwtService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import com.finwise.authservice.exception.BusinessException;

import java.time.Instant;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;

    public void register(RegisterRequest req) {
        if (userRepository.existsByEmail(req.email().toLowerCase().trim())) {
            throw BusinessException.conflict("EMAIL_ALREADY_EXISTS");
        }


        User user = User.builder()
                .email(req.email().toLowerCase().trim())
                .fullName(req.fullName().trim())
                .passwordHash(passwordEncoder.encode(req.password()))
                .createdAt(Instant.now())
                .build();

        userRepository.save(user);
    }

    public AuthResponse login(LoginRequest req) {
        var email = req.email().toLowerCase().trim();
        var user = userRepository.findByEmail(email)
                .orElseThrow(() -> BusinessException.unauthorized("INVALID_CREDENTIALS"));

        if (!passwordEncoder.matches(req.password(), user.getPasswordHash())) {
            throw BusinessException.unauthorized("INVALID_CREDENTIALS");
        }


        String token = jwtService.generateAccessToken(user.getEmail());
        return new AuthResponse(token, "Bearer");
    }
}
