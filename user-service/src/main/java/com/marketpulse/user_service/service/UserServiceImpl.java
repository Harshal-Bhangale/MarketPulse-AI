package com.marketpulse.user_service.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import com.marketpulse.user_service.entity.User;
import com.marketpulse.user_service.exception.UserNotFoundException;
import com.marketpulse.user_service.feign.AuthClient;
import com.marketpulse.user_service.repository.UserRepository;

import java.util.List;

@Service
public class UserServiceImpl implements UserService {

    private static final Logger log = LoggerFactory.getLogger(UserServiceImpl.class);

    private final UserRepository repo;
    private final AuthClient authClient;

    public UserServiceImpl(UserRepository repo, AuthClient authClient) {
        this.repo = repo;
        this.authClient = authClient;
    }

    @Override
    public User createUser(User user) {
        log.debug("Saving new user to DB: {}", user.getId());
        return repo.save(user);
    }

    @Override
    public User getUserById(String id) {
        log.debug("Fetching user by id={}", id);

        return repo.findById(id)
                .orElseThrow(() -> {
                    log.error("User not found id={}", id);
                    return new UserNotFoundException("User not found");
                });
    }

    @Override
    public List<User> getAllUsers() {
        log.debug("Fetching all users");
        return repo.findAll();
    }

    @Override
    public User updateUser(String id, User user) {
        log.info("Updating user id={}", id);

        User existing = getUserById(id);
        existing.setName(user.getName());
        existing.setEmail(user.getEmail());
        existing.setPhone(user.getPhone());
        existing.setAddress(user.getAddress());

        return repo.save(existing);
    }

    @Override
    public void deleteUser(String id) {
        log.warn("Deleting user id={}", id);
        repo.delete(getUserById(id));
        log.warn("Deleting auth record for username={}", id);
        authClient.deleteUser(id);
    }
}