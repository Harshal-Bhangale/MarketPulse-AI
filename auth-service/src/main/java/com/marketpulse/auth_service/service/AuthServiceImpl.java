package com.marketpulse.auth_service.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.marketpulse.auth_service.dto.AuthResponse;
import com.marketpulse.auth_service.dto.LoginRequest;
import com.marketpulse.auth_service.dto.RegisterRequest;
import com.marketpulse.auth_service.entity.UserAuth;
import com.marketpulse.auth_service.exception.AuthException;
import com.marketpulse.auth_service.repository.AuthRepository;
import com.marketpulse.auth_service.security.JwtUtil;

@Service
public class AuthServiceImpl implements AuthService {

    private static final Logger log = LoggerFactory.getLogger(AuthServiceImpl.class);

    private final AuthRepository repo;
    private final JwtUtil jwtUtil;
    private final PasswordEncoder encoder;

    public AuthServiceImpl(AuthRepository repo, JwtUtil jwtUtil, PasswordEncoder encoder) {
        this.repo = repo;
        this.jwtUtil = jwtUtil;
        this.encoder = encoder;
    }

    @Override
    public AuthResponse register(RegisterRequest req) {

        log.debug("Checking if username exists: {}", req.username);

        if (repo.findByUsername(req.username).isPresent()) {
            log.warn("Username {} already exists", req.username);
            throw new AuthException("Username already exists");
        }

        if ("ADMIN".equalsIgnoreCase(req.role) && repo.existsByRole("ADMIN")) {
            log.warn("Admin account already exists");
            throw new AuthException("Admin already exists");
        }

        log.info("Creating new user: {}", req.username);

        UserAuth user = new UserAuth();

        user.setUsername(req.username);
        user.setPassword(encoder.encode(req.password));
        user.setRole(req.role);

        repo.save(user);

        String token = jwtUtil.generateToken(user.getUsername(), user.getRole());

        log.info("User registered successfully: {}", req.username);

        AuthResponse res = new AuthResponse();
        res.username = user.getUsername();
        res.token = token;
        res.role = user.getRole();

        return res;
    }

    @Override
    public AuthResponse login(LoginRequest req) {

        log.debug("Login attempt for username={}", req.username);

        UserAuth user = repo.findByUsername(req.username)
                .orElseThrow(() -> {
                    log.error("Login failed: User {} not found", req.username);
                    return new AuthException("User not found");
                });

        if (!encoder.matches(req.password, user.getPassword())) {
            log.error("Login failed for {}: Wrong password", req.username);
            throw new AuthException("Invalid credentials");
        }

        String token = jwtUtil.generateToken(user.getUsername(), user.getRole());

        log.info("Login successful for username={}", req.username);

        AuthResponse res = new AuthResponse();
        res.username = user.getUsername();
        res.token = token;
        res.role = user.getRole();

        return res;
    }

    @Override
    public void deleteUser(String username) {
        log.warn("Deleting auth record for username={}", username);
        UserAuth user = repo.findByUsername(username)
                .orElseThrow(() -> new AuthException("User not found in auth: " + username));
        repo.delete(user);
        log.info(" Auth record deleted for username={}", username);
    }
}