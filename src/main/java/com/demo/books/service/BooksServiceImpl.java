package com.demo.books.service;

import com.demo.books.dto.request.BookRequestDto;
import com.demo.books.dto.response.BookDetailResponseDto;
import com.demo.books.entity.Books;
import com.demo.books.enums.MessageKeyEnum;
import com.demo.books.repository.BooksRepository;
import com.demo.books.utils.MessageUtil;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class BooksServiceImpl implements BooksService {
    private final MessageUtil messageUtil;
    private final BooksRepository booksRepository;
    private final ModelMapper modelMapper;

    @Override
    public List<BookDetailResponseDto> findAll() {
        return booksRepository.findAll().stream()
                .map(books -> modelMapper.map(books, BookDetailResponseDto.class))
                .toList();
    }

    @Override
    public BookDetailResponseDto create(BookRequestDto requestDto) {
        Books books = modelMapper.map(requestDto, Books.class);
        return modelMapper.map(booksRepository.save(books), BookDetailResponseDto.class);
    }

    @Override
    public BookDetailResponseDto update(Long id, BookRequestDto requestDto) {
        Optional<Books> books = booksRepository.findById(id);

        if (books.isEmpty()) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, messageUtil.get(MessageKeyEnum.ERROR_BOOK_NOT_FOUND));
        }

        modelMapper.map(requestDto, books.get());
        return modelMapper.map(booksRepository.save(books.get()), BookDetailResponseDto.class);
    }

    @Override
    public void delete(Long id) {
        Optional<Books> books = booksRepository.findById(id);

        if (books.isEmpty()) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, messageUtil.get(MessageKeyEnum.ERROR_BOOK_NOT_FOUND));
        }

        booksRepository.delete(books.get());
    }
}
