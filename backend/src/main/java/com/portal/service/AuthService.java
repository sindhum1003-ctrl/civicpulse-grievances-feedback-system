package com.portal.service;

import com.portal.dto.AuthResponse;
import com.portal.model.User;
import com.portal.repo.UserRepository;
import com.portal.security.JwtUtil;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class AuthService {

    private final UserRepository userRepo;
    private final JwtUtil jwtUtil;
    private final BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();

    public AuthService(UserRepository userRepo, JwtUtil jwtUtil) {
        this.userRepo = userRepo;
        this.jwtUtil = jwtUtil;
    }

    public AuthResponse register(String name, String email, String password) {
        if (userRepo.findByEmail(email).isPresent())
            throw new RuntimeException("Email already exists");

        User u = User.builder()
                .name(name)
                .email(email)
                .password(encoder.encode(password))
                .role(User.Role.CITIZEN)
                .build();

        userRepo.save(u);
        String token = jwtUtil.generateToken(u.getEmail(), 1000L * 60 * 60 * 24 * 7);


        return new AuthResponse(token, u.getId(), u.getName(), u.getEmail(), u.getRole().name());
    }

public AuthResponse login(String email, String password) {
    Optional<User> ou = userRepo.findByEmail(email);
    if (ou.isEmpty()) throw new RuntimeException("Invalid credentials");

    User u = ou.get();
    if (!encoder.matches(password, u.getPassword()))
        throw new RuntimeException("Invalid credentials");

    // Use email as subject consistently
    String token = jwtUtil.generateToken(u.getEmail(), 1000L * 60 * 60 * 24 * 7);

    return new AuthResponse(token, u.getId(), u.getName(), u.getEmail(), u.getRole().name());
}

}
