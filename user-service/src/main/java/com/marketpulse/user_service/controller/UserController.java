package com.marketpulse.user_service.controller;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.*;

import com.marketpulse.user_service.entity.User;
import com.marketpulse.user_service.exception.UserNotFoundException;
import com.marketpulse.user_service.service.UserService;

import jakarta.validation.Valid;
import java.util.List;

@RestController
@RequestMapping("/users")
public class UserController {

    private static final Logger log = LoggerFactory.getLogger(UserController.class);

    private final UserService service;

    public UserController(UserService service) {
        this.service = service;
    }


    @PostMapping
    public User createUser(
            @Valid @RequestBody User user,
            @RequestHeader("X-USERNAME") String usernameFromToken,
            @RequestHeader("X-ROLE") String roleFromToken
    ) {
        log.info("Create User Request → tokenUser={}, role={}", sanitize(usernameFromToken), sanitize(roleFromToken));

        if (roleFromToken.equals("ADMIN")) {
            log.warn("ADMIN tried to create a user profile");
            throw new UserNotFoundException("Admin cannot create user profiles");
        }

        boolean exists = false;
        try {
            service.getUserById(usernameFromToken);
            exists = true;

        } catch (UserNotFoundException e) {
            log.debug("User does not exist yet, safe to create: {}", sanitize(usernameFromToken));
        }

        if (exists) {
            log.warn("User {} already exists", sanitize(usernameFromToken));
            throw new UserNotFoundException("User already exists. Please use update instead.");
        }

        user.setId(usernameFromToken);
        user.setRole(roleFromToken);

        log.info("User profile created for {}", sanitize(usernameFromToken));
        return service.createUser(user);
    }

    @GetMapping("/{username}")
    public User getUser(
            @PathVariable("username") String username,
            @RequestHeader("X-USERNAME") String loggedInUser,
            @RequestHeader("X-ROLE") String role
    ) {
        log.info("Get user request → username={}, requestedBy={}, role={}", sanitize(username), sanitize(loggedInUser), sanitize(role));

        if (!username.equals(loggedInUser) && !role.equals("ADMIN")) {
            log.warn("Access denied → {} tried to access {}", sanitize(loggedInUser), sanitize(username));
            throw new UserNotFoundException("Access denied");
        }

        return service.getUserById(username);
    }

    @GetMapping
    public List<User> getAllUsers(@RequestHeader("X-ROLE") String role) {

        log.info("ADMIN Fetch All Users Request");

        if (!role.equals("ADMIN")) {
            log.warn("Non-admin tried to view all users");
            throw new UserNotFoundException("Access denied: Only admin can view all users");
        }

        return service.getAllUsers();
    }

    @PutMapping("/{username}")
    public User updateUser(
            @PathVariable("username") String username,
            @Valid @RequestBody User user,
            @RequestHeader("X-USERNAME") String loggedInUser,
            @RequestHeader("X-ROLE") String role
    ) {
         log.info("Update User Request → update={}, requestedBy={}, role={}", sanitize(username), sanitize(loggedInUser), sanitize(role));

        if (!username.equals(loggedInUser) && !role.equals("ADMIN")) {
            log.warn("Unauthorized update attempt by {}", sanitize(loggedInUser));
            throw new UserNotFoundException("Access denied");
        }

        user.setId(username);
        return service.updateUser(username, user);
    }

    @DeleteMapping("/{username}")
    public String deleteUser(
            @PathVariable("username") String username,
            @RequestHeader("X-USERNAME") String loggedInUser,
            @RequestHeader("X-ROLE") String role
    ) {
        log.info("Delete User Request → delete={}, requestedBy={}, role={}", sanitize(username), sanitize(loggedInUser), sanitize(role));

        if (!username.equals(loggedInUser) && !role.equals("ADMIN")) {
            log.warn("Unauthorized delete attempt by {}", sanitize(loggedInUser));
            throw new UserNotFoundException("Access denied");
        }

        service.deleteUser(username);
        return "User deleted successfully";
    }

    private String sanitize(String input) {
        if (input == null) return "null";
        return input.replaceAll("[\r\n]", "_");
    }
}
