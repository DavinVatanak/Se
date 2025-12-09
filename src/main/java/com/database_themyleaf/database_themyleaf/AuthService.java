package com.database_themyleaf.database_themyleaf;

import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;

    public AuthService(UserRepository userRepository, PasswordEncoder passwordEncoder, JwtUtil jwtUtil) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtUtil = jwtUtil;
    }

    @Transactional
    public AuthResponse register(RegisterRequest request) {
        System.out.println("[AuthService] Registering user: " + request.getUsername());
        if (userRepository.existsByUsername(request.getUsername())) {
            throw new IllegalArgumentException("Username already exists: " + request.getUsername());
        }

        UserEntity user = new UserEntity();
        user.username = request.getUsername();
        user.password = passwordEncoder.encode(request.getPassword());
        userRepository.save(user);
        System.out.println("[AuthService] Saved user with ID: " + user.id);

        String token = jwtUtil.generateToken(user.username);
        System.out.println("[AuthService] Generated token for user: " + user.username);
        return new AuthResponse(user.username, token);
    }

    public AuthResponse login(LoginRequest request) {
        System.out.println("[AuthService] Login attempt for user: " + request.getUsername());
        UserEntity user = userRepository.findByUsername(request.getUsername())
                .orElseThrow(() -> new BadCredentialsException("Invalid username or password"));

        if (!passwordEncoder.matches(request.getPassword(), user.password)) {
            throw new BadCredentialsException("Invalid username or password");
        }

        String token = jwtUtil.generateToken(user.username);
        System.out.println("[AuthService] Login successful for user: " + user.username);
        return new AuthResponse(user.username, token);
    }
}
