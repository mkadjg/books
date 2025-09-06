package com.demo.books.service;

import com.demo.books.dto.request.TransactionRequestDto;
import com.demo.books.dto.response.TransactionResponseDto;
import com.demo.books.entity.Books;
import com.demo.books.entity.Transactions;
import com.demo.books.entity.Users;
import com.demo.books.enums.MessageKeyEnum;
import com.demo.books.repository.BooksRepository;
import com.demo.books.repository.TransactionsRepository;
import com.demo.books.utils.MessageUtil;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class TransactionServiceImpl implements TransactionService {
    private final MessageUtil messageUtil;
    private final ModelMapper modelMapper;
    private final BooksRepository booksRepository;
    private final TransactionsRepository transactionsRepository;

    @Override
    @Transactional
    public TransactionResponseDto purchase(TransactionRequestDto requestDto) {
        Integer quantity = requestDto.getQuantity();

        Optional<Books> books = booksRepository.findById(requestDto.getBookId());

        if (books.isEmpty() || books.get().getStock() < quantity) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, messageUtil.get(MessageKeyEnum.ERROR_INSUFFICIENT_STOCK));
        }

        books.get().setStock(books.get().getStock() - quantity);
        booksRepository.saveAndFlush(books.get());

        Transactions transaction = Transactions.builder()
                .users(Users.builder().id(requestDto.getUserId()).build())
                .books(books.get())
                .quantity(quantity)
                .totalPrice(books.get().getPrice().multiply(BigDecimal.valueOf(quantity)))
                .build();

        return modelMapper.map(transactionsRepository.saveAndFlush(transaction), TransactionResponseDto.class);
    }

    @Override
    public List<TransactionResponseDto> history(Long userId) {
        return transactionsRepository.findByUserId(userId)
                .stream()
                .map(transaction -> modelMapper.map(transaction, TransactionResponseDto.class))
                .toList();
    }
}
