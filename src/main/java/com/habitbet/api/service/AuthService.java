package com.habitbet.api.service;

import com.habitbet.api.dto.request.LoginRequest;
import com.habitbet.api.dto.request.RegisterRequest;
import com.habitbet.api.dto.response.AuthResponse;
import com.habitbet.api.entity.User;
import com.habitbet.api.entity.enums.Role;
import com.habitbet.api.exception.ConflictException;
import com.habitbet.api.exception.UnauthorizedException;
import com.habitbet.api.repository.UserRepository;
import com.habitbet.api.security.JwtTokenProvider;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtTokenProvider jwtTokenProvider;

    public AuthResponse register(RegisterRequest request) {
        if (userRepository.existsByEmail(request.email())) {
            throw new ConflictException("Email đã tồn tại trong hệ thống");
        }

        User user = User.builder()
                .email(request.email())
                .password(passwordEncoder.encode(request.password()))
                .fullName(request.fullName())
                .gems(10) // Vốn khởi nghiệp
                .role(Role.USER)
                .build();

        user = userRepository.save(user);

        String token = jwtTokenProvider.generateToken(user);
        return new AuthResponse(token, user.getId(), user.getEmail(), user.getFullName(), user.getGems());
    }

    public AuthResponse login(LoginRequest request) {
        User user = userRepository.findByEmail(request.email())
                .orElseThrow(() -> new UnauthorizedException("Email hoặc mật khẩu không chính xác"));

        if (!passwordEncoder.matches(request.password(), user.getPassword())) {
            throw new UnauthorizedException("Email hoặc mật khẩu không chính xác");
        }

        String token = jwtTokenProvider.generateToken(user);
        return new AuthResponse(token, user.getId(), user.getEmail(), user.getFullName(), user.getGems());
    }
}
