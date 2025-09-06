package com.demo.books.service;

import com.demo.books.dto.request.ManageProfileRequestDto;
import com.demo.books.dto.request.RegisterUserRequestDto;
import com.demo.books.dto.response.UserProfileResponseDto;

public interface UsersService {
    UserProfileResponseDto register(RegisterUserRequestDto requestDto);
    UserProfileResponseDto manageProfile(Long id, ManageProfileRequestDto requestDto);
}
