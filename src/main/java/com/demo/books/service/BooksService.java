package com.demo.books.service;

import com.demo.books.dto.request.BookRequestDto;
import com.demo.books.dto.response.BookDetailResponseDto;

import java.util.List;

public interface BooksService {
    List<BookDetailResponseDto> findAll();
    BookDetailResponseDto create(BookRequestDto requestDto);
    BookDetailResponseDto update(Long id, BookRequestDto requestDto);
    void delete(Long id);
}
