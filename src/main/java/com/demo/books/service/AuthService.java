package com.demo.books.service;

import com.demo.books.dto.request.LoginRequestDto;

public interface AuthService {
    String login(LoginRequestDto requestDto);
}
