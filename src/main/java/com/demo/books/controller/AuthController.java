package com.demo.books.controller;

import com.demo.books.dto.request.LoginRequestDto;
import com.demo.books.dto.response.ApiResponse;
import com.demo.books.enums.MessageKeyEnum;
import com.demo.books.service.AuthService;
import com.demo.books.utils.MessageUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {
    private final MessageUtil messageUtil;
    private final AuthService authService;

    @PostMapping("/login")
    public ResponseEntity<ApiResponse<String>> login(@RequestBody LoginRequestDto requestDto) {
        return ResponseEntity.ok(ApiResponse
                .success(
                        messageUtil.get(MessageKeyEnum.SUCCESS_LOGIN),
                        authService.login(requestDto)
                ));
    }
}
