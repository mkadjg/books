package com.demo.books.controller;

import com.demo.books.dto.request.ManageProfileRequestDto;
import com.demo.books.dto.request.RegisterUserRequestDto;
import com.demo.books.dto.response.ApiResponse;
import com.demo.books.dto.response.UserProfileResponseDto;
import com.demo.books.enums.MessageKeyEnum;
import com.demo.books.service.UsersService;
import com.demo.books.utils.MessageUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/users")
@RequiredArgsConstructor
public class UsersController {
    private final MessageUtil messageUtil;
    private final UsersService usersService;

    @PostMapping("/register")
    public ResponseEntity<ApiResponse<UserProfileResponseDto>> register(@RequestBody RegisterUserRequestDto requestDto) {
        return ResponseEntity.ok(ApiResponse
                .success(
                        messageUtil.get(MessageKeyEnum.SUCCESS_REGISTER),
                        usersService.register(requestDto)
                ));
    }

    @PutMapping("/{id}/manage-profile")
    public ResponseEntity<ApiResponse<UserProfileResponseDto>> manageProfile(
            @PathVariable Long id,
            @RequestBody ManageProfileRequestDto requestDto
    ) {
        return ResponseEntity.ok(ApiResponse
                .success(
                        messageUtil.get(MessageKeyEnum.SUCCESS_MANAGE_PROFILE),
                        usersService.manageProfile(id, requestDto)
                ));
    }

}
