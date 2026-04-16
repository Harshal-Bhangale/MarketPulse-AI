package com.marketpulse.user_service.service;



import java.util.List;

import com.marketpulse.user_service.entity.User;

public interface UserService {

    User createUser(User user);

    User getUserById(String id);

    List<User> getAllUsers();

    User updateUser(String id, User user);

    void deleteUser(String id);
}
