package com.marketpulse.auth_service.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class PasswordConfig {

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
}










/*
PasswordEncoder is used to securely hash user passwords using algorithms like BCrypt.
The hashed password is stored in the database, and
during login, the raw password is matched against the stored hash using the matches() method.
Default Algorithm - BCrypt
Other Algorithm -
    1. SCrypt (Memory intensive; and slower than BCrypt)
    2. PBKDF2 (Banking systems and Government apps)
    3. Argon2 (Modern and Strongest) -> Very Secure and Uses memory + CPU + parallelism
 */


/*
Migration involves analyzing the existing system, introducing the new system with backward compatibility,
gradually transitioning data and users, testing thoroughly, monitoring the system,
and finally removing support for the old implmentation.

Shifting old house --> new house
1. Check old house
2. Prepare new house
3. Keep both houses temp.
4. Move item gradually
5. Verify everything
6. Finally leave old house
 */
