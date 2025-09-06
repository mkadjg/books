package com.demo.books.controller;

import com.demo.books.dto.request.BookRequestDto;
import com.demo.books.dto.response.ApiListResponse;
import com.demo.books.dto.response.ApiResponse;
import com.demo.books.dto.response.BookDetailResponseDto;
import com.demo.books.enums.MessageKeyEnum;
import com.demo.books.service.BooksService;
import com.demo.books.utils.MessageUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/books")
@RequiredArgsConstructor
public class BooksController {
    private final MessageUtil messageUtil;
    private final BooksService booksService;

    @GetMapping
    public ResponseEntity<ApiListResponse<BookDetailResponseDto>> findAll() {
        return ResponseEntity.ok(ApiListResponse
                .success(
                        messageUtil.get(MessageKeyEnum.SUCCESS_RETRIEVE_BOOKS),
                        booksService.findAll()
                ));
    }

    @PostMapping
    public ResponseEntity<ApiResponse<BookDetailResponseDto>> create(@RequestBody BookRequestDto requestDto) {
        return ResponseEntity.ok(ApiResponse
                .success(
                        messageUtil.get(MessageKeyEnum.SUCCESS_CREATE_BOOKS),
                        booksService.create(requestDto)
                ));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<BookDetailResponseDto>> update(
            @PathVariable Long id,
            @RequestBody BookRequestDto requestDto
    ) {
        return ResponseEntity.ok(ApiResponse
                .success(
                        messageUtil.get(MessageKeyEnum.SUCCESS_UPDATE_BOOKS),
                        booksService.update(id, requestDto)
                ));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<String>> delete(@PathVariable Long id) {
        booksService.delete(id);
        return ResponseEntity.ok(ApiResponse
                .success(
                        messageUtil.get(MessageKeyEnum.SUCCESS_DELETE_BOOKS),
                        null
                ));
    }
}
