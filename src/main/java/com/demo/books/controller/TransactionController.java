package com.demo.books.controller;

import com.demo.books.dto.request.TransactionRequestDto;
import com.demo.books.dto.response.ApiListResponse;
import com.demo.books.dto.response.ApiResponse;
import com.demo.books.dto.response.TransactionResponseDto;
import com.demo.books.enums.MessageKeyEnum;
import com.demo.books.service.TransactionService;
import com.demo.books.utils.MessageUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/transaction")
@RequiredArgsConstructor
public class TransactionController {
    private final MessageUtil messageUtil;
    private final TransactionService transactionService;

    @PostMapping("/purchase")
    public ResponseEntity<ApiResponse<TransactionResponseDto>> purchase(@RequestBody TransactionRequestDto requestDto) {
        return ResponseEntity.ok(ApiResponse
                .success(
                        messageUtil.get(MessageKeyEnum.SUCCESS_PURCHASE),
                        transactionService.purchase(requestDto)
                ));
    }

    @GetMapping("/history")
    public ResponseEntity<ApiListResponse<TransactionResponseDto>> history(@RequestParam Long userId) {
        return ResponseEntity.ok(ApiListResponse
                .success(
                        messageUtil.get(MessageKeyEnum.SUCCESS_RETRIEVE_HISTORY),
                        transactionService.history(userId)
                ));
    }
}
