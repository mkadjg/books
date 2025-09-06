package com.demo.books.service;

import com.demo.books.dto.request.ManageProfileRequestDto;
import com.demo.books.dto.request.RegisterUserRequestDto;
import com.demo.books.dto.response.UserProfileResponseDto;
import com.demo.books.entity.Users;
import com.demo.books.enums.MessageKeyEnum;
import com.demo.books.repository.UsersRepository;
import com.demo.books.utils.MessageUtil;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.modelmapper.ModelMapper;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.server.ResponseStatusException;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class UsersServiceTest {

    @Mock
    private UsersRepository usersRepository;

    @Mock
    private ModelMapper modelMapper;

    @Mock
    private PasswordEncoder passwordEncoder;

    @Mock
    private MessageUtil messageUtil;

    @InjectMocks
    private UsersServiceImpl userService;

    private RegisterUserRequestDto givenRegisterRequest;
    private ManageProfileRequestDto givenManageRequest;
    private Users expectedUser;
    private UserProfileResponseDto expectedResponseDto;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);

        givenRegisterRequest = new RegisterUserRequestDto();
        givenRegisterRequest.setUsername("sandi");
        givenRegisterRequest.setPassword("password123");

        givenManageRequest = new ManageProfileRequestDto();
        givenManageRequest.setFullName("Sandi Updated");

        expectedUser = new Users();
        expectedUser.setId(1L);
        expectedUser.setUsername("sandi");
        expectedUser.setPassword("encodedPassword");

        expectedResponseDto = new UserProfileResponseDto();
        expectedResponseDto.setId(1L);
        expectedResponseDto.setUsername("sandi");
    }

    @Test
    void register_success() {
        when(modelMapper.map(givenRegisterRequest, Users.class)).thenReturn(expectedUser);
        when(passwordEncoder.encode("password123")).thenReturn("encodedPassword");
        when(usersRepository.save(expectedUser)).thenReturn(expectedUser);
        when(modelMapper.map(expectedUser, UserProfileResponseDto.class)).thenReturn(expectedResponseDto);

        UserProfileResponseDto result = userService.register(givenRegisterRequest);

        assertNotNull(result);
        assertEquals("sandi", result.getUsername());
        verify(passwordEncoder).encode("password123");
        verify(usersRepository).save(expectedUser);
    }

    @Test
    void manage_profile_success() {
        Long id = 1L;
        expectedUser.setFullName("Sandi Updated");
        expectedResponseDto.setFullName("Sandi Updated");

        when(usersRepository.findById(id)).thenReturn(Optional.of(expectedUser));
        when(usersRepository.save(expectedUser)).thenReturn(expectedUser);
        when(modelMapper.map(expectedUser, UserProfileResponseDto.class)).thenReturn(expectedResponseDto);

        UserProfileResponseDto result = userService.manageProfile(id, givenManageRequest);

        assertEquals("Sandi Updated", result.getFullName());
        verify(usersRepository).save(expectedUser);
    }

    @Test
    void manageProfile_userNotFound_shouldThrowException() {
        when(usersRepository.findById(99L)).thenReturn(Optional.empty());
        when(messageUtil.get(MessageKeyEnum.ERROR_USER_NOT_FOUND)).thenReturn("User not found");

        ResponseStatusException ex = assertThrows(ResponseStatusException.class,
                () -> userService.manageProfile(99L, givenManageRequest));

        assertEquals(HttpStatus.NOT_FOUND, ex.getStatusCode());
        assertEquals("User not found", ex.getReason());
        verify(usersRepository).findById(99L);
        verify(usersRepository, never()).save(any());
    }
}
