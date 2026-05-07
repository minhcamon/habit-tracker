package com.habitbet.api.security;

import com.habitbet.api.entity.User;
import org.springframework.stereotype.Component;

@Component
public class JwtTokenProvider {
    
    // Giả lập cấp phát JWT Token (Phase 1)
    public String generateToken(User user) {
        return "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9.mock_token_for_" + user.getId();
    }
}
