package com.demo.books.controller;

import com.demo.books.dto.request.ManageProfileRequestDto;
import com.demo.books.dto.request.RegisterUserRequestDto;
import com.demo.books.dto.response.UserProfileResponseDto;
import com.demo.books.enums.MessageKeyEnum;
import com.demo.books.service.UsersService;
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
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(UsersController.class)
class UsersControllerTest {

    @Autowired
    MockMvc mockMvc;

    @MockitoBean
    UsersService usersService;

    @MockitoBean
    MessageUtil messageUtil;

    @Autowired
    ObjectMapper objectMapper;

    RegisterUserRequestDto givenRegisterUserRequest = RegisterUserRequestDto.builder()
            .username("test")
            .password("test123")
            .fullName("Test New")
            .email("test@gmail.com")
            .address("address 123 st")
            .build();

    ManageProfileRequestDto givenManageProfileRequest = ManageProfileRequestDto.builder()
            .username("test")
            .fullName("Test New")
            .email("test@gmail.com")
            .address("address 123 st")
            .build();

    UserProfileResponseDto expectedUserProfile = UserProfileResponseDto.builder()
            .id(1L)
            .username("test")
            .fullName("Test New")
            .email("test@gmail.com")
            .address("address 123 st")
            .build();

    @Test
    void register_success() throws Exception {
        Mockito.when(usersService.register(givenRegisterUserRequest))
                .thenReturn(expectedUserProfile);
        Mockito.when(messageUtil.get(MessageKeyEnum.SUCCESS_REGISTER))
                .thenReturn("Successfully register new user");

        mockMvc.perform(post("/users/register")
                        .contentType(MediaType.APPLICATION_JSON.toString())
                        .content(objectMapper.writeValueAsString(givenRegisterUserRequest)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.data.id").value(expectedUserProfile.getId()))
                .andExpect(jsonPath("$.message").value("Successfully register new user"));
    }

    @Test
    void manage_profile_success() throws Exception {
        Mockito.when(usersService.manageProfile(1L, givenManageProfileRequest))
                .thenReturn(expectedUserProfile);
        Mockito.when(messageUtil.get(MessageKeyEnum.SUCCESS_MANAGE_PROFILE))
                .thenReturn("Successfully update profile");

        mockMvc.perform(put("/users/1/manage-profile")
                        .contentType(MediaType.APPLICATION_JSON.toString())
                        .content(objectMapper.writeValueAsString(givenRegisterUserRequest)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.data.id").value(expectedUserProfile.getId()))
                .andExpect(jsonPath("$.message").value("Successfully update profile"));
    }

}
