package com.demo.books.service;

import com.demo.books.dto.request.TransactionRequestDto;
import com.demo.books.dto.response.TransactionResponseDto;
import com.demo.books.dto.response.UserProfileResponseDto;
import com.demo.books.entity.Books;
import com.demo.books.entity.Transactions;
import com.demo.books.entity.Users;
import com.demo.books.enums.MessageKeyEnum;
import com.demo.books.repository.BooksRepository;
import com.demo.books.repository.TransactionsRepository;
import com.demo.books.utils.MessageUtil;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.modelmapper.ModelMapper;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.web.server.ResponseStatusException;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

class TransactionServiceTest {

    @Mock
    private BooksRepository booksRepository;

    @Mock
    private TransactionsRepository transactionsRepository;

    @Mock
    private ModelMapper modelMapper;

    @Mock
    private MessageUtil messageUtil;

    @InjectMocks
    private TransactionServiceImpl transactionService;

    private Books book;
    private Users user;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);

        book = new Books();
        book.setId(1L);
        book.setTitle("Book 1");
        book.setPrice(BigDecimal.valueOf(10000));
        book.setStock(10);

        user = new Users();
        user.setId(1L);
        user.setUsername("sandi");
    }

    @Test
    void purchase_successful() {
        TransactionRequestDto request = new TransactionRequestDto();
        request.setBookId(1L);
        request.setUserId(1L);
        request.setQuantity(2);

        Transactions savedTransaction = Transactions.builder()
                .id(1L)
                .books(book)
                .quantity(2)
                .totalPrice(BigDecimal.valueOf(20000))
                .users(Users.builder().id(1L).build())
                .build();

        TransactionResponseDto responseDto = new TransactionResponseDto();
        responseDto.setId(1L);
        responseDto.setQuantity(2);
        responseDto.setTotalPrice(BigDecimal.valueOf(20000));

        when(booksRepository.findById(1L)).thenReturn(Optional.of(book));
        when(transactionsRepository.saveAndFlush(any(Transactions.class))).thenReturn(savedTransaction);
        when(modelMapper.map(savedTransaction, TransactionResponseDto.class)).thenReturn(responseDto);

        TransactionResponseDto response = transactionService.purchase(request);

        assertNotNull(response);
        assertEquals(2, response.getQuantity());
        assertEquals(BigDecimal.valueOf(20000), response.getTotalPrice());
        verify(booksRepository).saveAndFlush(book);
        verify(transactionsRepository).saveAndFlush(any(Transactions.class));
    }

    @Test
    void purchase_insufficientStock_throwsException() {
        TransactionRequestDto request = new TransactionRequestDto();
        request.setBookId(1L);
        request.setUserId(1L);
        request.setQuantity(5);

        when(booksRepository.findByBookIdAndLock(1L)).thenReturn(Optional.of(book));
        when(messageUtil.get(MessageKeyEnum.ERROR_INSUFFICIENT_STOCK)).thenReturn("Insufficient stock");

        ResponseStatusException exception = assertThrows(ResponseStatusException.class,
                () -> transactionService.purchase(request));

        assertEquals(HttpStatusCode.valueOf(400), exception.getStatusCode());
        assertEquals("Insufficient stock", exception.getReason());
    }

    @Test
    void purchase_bookNotFound_throwsException() {
        TransactionRequestDto request = new TransactionRequestDto();
        request.setBookId(1L);
        request.setUserId(1L);
        request.setQuantity(1);

        when(booksRepository.findByBookIdAndLock(1L)).thenReturn(Optional.empty());
        when(messageUtil.get(MessageKeyEnum.ERROR_INSUFFICIENT_STOCK)).thenReturn("Insufficient stock");

        ResponseStatusException exception = assertThrows(ResponseStatusException.class,
                () -> transactionService.purchase(request));

        assertEquals(HttpStatusCode.valueOf(400), exception.getStatusCode());
        assertEquals("Insufficient stock", exception.getReason());
    }

    @Test
    void history_success() {
        Transactions transaction = Transactions.builder()
                .id(1L)
                .users(user)
                .books(book)
                .quantity(1)
                .totalPrice(BigDecimal.valueOf(10000))
                .build();

        TransactionResponseDto responseDto = new TransactionResponseDto();
        responseDto.setId(1L);
        responseDto.setTotalPrice(BigDecimal.valueOf(10000));

        when(transactionsRepository.findByUserId(1L)).thenReturn(List.of(transaction));
        when(modelMapper.map(transaction, TransactionResponseDto.class)).thenReturn(responseDto);

        List<TransactionResponseDto> history = transactionService.history(1L);

        assertEquals(1, history.size());
        assertEquals(1L, history.getFirst().getId());
        verify(transactionsRepository).findByUserId(1L);
    }

}
