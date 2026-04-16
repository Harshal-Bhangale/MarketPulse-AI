package com.marketpulse.auth_service.controller;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.*;

import com.marketpulse.auth_service.dto.AuthResponse;
import com.marketpulse.auth_service.dto.LoginRequest;
import com.marketpulse.auth_service.dto.RegisterRequest;
import com.marketpulse.auth_service.service.AuthService;

@RestController
@RequestMapping("/auth")
public class AuthController {
    private static final Logger log = LoggerFactory.getLogger(AuthController.class);
    private final AuthService service;
    public AuthController(AuthService service) {
        this.service = service;
    }
    @PostMapping("/register")
    public AuthResponse register(@RequestBody RegisterRequest req) {

        log.info("Register request received for username={}", req.username);
        return service.register(req);
    }

    @PostMapping("/login")
    public AuthResponse login(@RequestBody LoginRequest req) {

        log.info("Login request received for username={}", req.username);
        return service.login(req);
    }

    @DeleteMapping("/delete/{username}")
    public String deleteUser(@PathVariable String username) {
        log.info(" Delete auth request for username={}", username);
        service.deleteUser(username);
        return "Auth record deleted for: " + username;
    }

    @GetMapping("/health-check")
    public String getHealth(){
        return "Auth service is running on port 8081...!!!";
    }
}

/*
@HttpMethod("/endpoint")
public ReturnType methodName(@ResponseBody / @PathVariable / @RequestParam Type req){
    log.info("Message {}", variable);
    return server.method(req);
}
 */
