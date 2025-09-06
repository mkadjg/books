package com.demo.books.service;

import com.demo.books.dto.request.LoginRequestDto;
import com.demo.books.entity.Users;
import com.demo.books.enums.MessageKeyEnum;
import com.demo.books.repository.UsersRepository;
import com.demo.books.utils.MessageUtil;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.server.ResponseStatusException;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.when;

class AuthServiceTest {

    @Mock
    UsersRepository usersRepository;

    @Mock
    PasswordEncoder passwordEncoder;

    @Mock
    MessageUtil messageUtil;

    @InjectMocks
    AuthServiceImpl authService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    LoginRequestDto givenLoginRequest = LoginRequestDto.builder()
            .username("sandi")
            .password("password123")
            .build();

    Users expectedUsers = Users.builder()
            .id(1L)
            .username("sandi")
            .password("hashedPassword")
            .build();

    @Test
    void login_success() {
        Users user = Users.builder()
                .id(1L)
                .username("sandi")
                .password("hashedPassword")
                .build();

        when(usersRepository.findByUsername("sandi")).thenReturn(Optional.of(user));
        when(passwordEncoder.matches("password123", "hashedPassword")).thenReturn(true);

        String token = authService.login(givenLoginRequest);

        assertEquals("this is token", token);
    }

    @Test
    void login_userNotFound_shouldThrowException() {
        when(usersRepository.findByUsername(givenLoginRequest.getUsername())).thenReturn(Optional.empty());
        when(messageUtil.get(MessageKeyEnum.ERROR_INVALID_CREDENTIAL)).thenReturn("Invalid username or password");

        ResponseStatusException ex = assertThrows(ResponseStatusException.class,
                () -> authService.login(givenLoginRequest));

        assertEquals(HttpStatus.UNAUTHORIZED, ex.getStatusCode());
    }

    @Test
    void login_wrongPassword_shouldThrowException() {
        when(usersRepository.findByUsername(givenLoginRequest.getUsername())).thenReturn(Optional.of(expectedUsers));
        when(passwordEncoder.matches(givenLoginRequest.getPassword(), expectedUsers.getPassword())).thenReturn(false);
        when(messageUtil.get(MessageKeyEnum.ERROR_INVALID_CREDENTIAL)).thenReturn("Invalid username or password");

        ResponseStatusException ex = assertThrows(ResponseStatusException.class,
                () -> authService.login(givenLoginRequest));

        assertEquals(HttpStatus.UNAUTHORIZED, ex.getStatusCode());
    }

}
