package com.caseStudy.user_service.controller;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.web.servlet.MockMvc;

import com.marketpulse.user_service.controller.UserController;
import com.marketpulse.user_service.entity.User;
import com.marketpulse.user_service.service.UserService;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(UserController.class)
class UserControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private UserService service;

    @Test
    void testGetUser_Success() throws Exception {
        User user = new User();
        user.setId("vijay");
        user.setName("Vijay");

        when(service.getUserById("vijay")).thenReturn(user);

        mockMvc.perform(get("/users/vijay")
                        .header("X-USERNAME", "vijay")
                        .header("X-ROLE", "USER"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("Vijay"));
    }
}