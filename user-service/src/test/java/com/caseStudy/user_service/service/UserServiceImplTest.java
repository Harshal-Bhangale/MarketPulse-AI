package com.caseStudy.user_service.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.marketpulse.user_service.entity.User;
import com.marketpulse.user_service.exception.UserNotFoundException;
import com.marketpulse.user_service.repository.UserRepository;
import com.marketpulse.user_service.service.UserServiceImpl;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class UserServiceImplTest {

    @Mock
    private UserRepository repo;

    @InjectMocks
    private UserServiceImpl service;

    @Test
    void testGetUserById_success() {
        User user = new User();
        user.setId("vijay");
        user.setName("Vijay");

        when(repo.findById("vijay")).thenReturn(Optional.of(user));

        User result = service.getUserById("vijay");

        assertEquals("Vijay", result.getName());
        verify(repo).findById("vijay");
    }

    @Test
    void testGetUserById_notFound() {
        when(repo.findById("unknown")).thenReturn(Optional.empty());

        assertThrows(UserNotFoundException.class,
                () -> service.getUserById("unknown"));
    }
}