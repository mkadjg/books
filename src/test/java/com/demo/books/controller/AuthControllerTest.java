package com.demo.books.controller;

import com.demo.books.dto.request.LoginRequestDto;
import com.demo.books.enums.MessageKeyEnum;
import com.demo.books.service.AuthService;
import com.demo.books.utils.MessageUtil;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.MediaType;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(AuthController.class)
class AuthControllerTest {

    @Autowired
    MockMvc mockMvc;

    @MockitoBean
    AuthService authService;

    @MockitoBean
    MessageUtil messageUtil;

    @Autowired
    ObjectMapper objectMapper;

    @Test
    void login_success() throws Exception {
        LoginRequestDto loginRequest = new LoginRequestDto();
        loginRequest.setUsername("sandi");
        loginRequest.setPassword("password123");

        String expectedToken = "this is token";
        Mockito.when(authService.login(Mockito.any(LoginRequestDto.class)))
                .thenReturn(expectedToken);
        Mockito.when(messageUtil.get(MessageKeyEnum.SUCCESS_LOGIN))
                .thenReturn("Successfully Login");

        mockMvc.perform(post("/auth/login")
                        .contentType(MediaType.APPLICATION_JSON.toString())
                        .content(objectMapper.writeValueAsString(loginRequest)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.data").value(expectedToken))
                .andExpect(jsonPath("$.message").value("Successfully Login"));
    }
}
