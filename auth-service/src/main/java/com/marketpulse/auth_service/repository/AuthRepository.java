package com.marketpulse.auth_service.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.marketpulse.auth_service.entity.UserAuth;

import java.util.Optional;

public interface AuthRepository extends JpaRepository<UserAuth, String> {
    Optional<UserAuth> findByUsername(String username);
    boolean existsByRole(String role);
}
