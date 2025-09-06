package com.demo.books.service;

import com.demo.books.dto.request.TransactionRequestDto;
import com.demo.books.dto.response.TransactionResponseDto;

import java.util.List;

public interface TransactionService {
    TransactionResponseDto purchase(TransactionRequestDto requestDto);
    List<TransactionResponseDto> history(Long userId);
}
