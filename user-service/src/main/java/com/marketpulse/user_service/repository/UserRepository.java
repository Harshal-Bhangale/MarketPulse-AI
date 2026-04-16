package com.marketpulse.user_service.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.marketpulse.user_service.entity.User;

import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, String> {

    // ✅ Custom query (useful for login / validation)
    Optional<User> findByEmail(String email);
}
