package com.demo.books.controller;

import com.demo.books.dto.request.TransactionRequestDto;
import com.demo.books.dto.response.BookDetailResponseDto;
import com.demo.books.dto.response.TransactionResponseDto;
import com.demo.books.dto.response.UserProfileResponseDto;
import com.demo.books.enums.MessageKeyEnum;
import com.demo.books.service.TransactionService;
import com.demo.books.utils.MessageUtil;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.MediaType;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;

import static org.hamcrest.Matchers.hasSize;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(TransactionController.class)
class TransactionControllerTest {

    @Autowired
    MockMvc mockMvc;

    @MockitoBean
    TransactionService transactionService;

    @MockitoBean
    MessageUtil messageUtil;

    @Autowired
    ObjectMapper objectMapper;

    TransactionRequestDto givenTransactionRequest = TransactionRequestDto.builder()
            .bookId(1L)
            .userId(1L)
            .quantity(2)
            .build();

    TransactionResponseDto expectedTransactionResponse = TransactionResponseDto.builder()
            .id(1L)
            .userProfile(UserProfileResponseDto.builder().id(1L).build())
            .bookDetail(BookDetailResponseDto.builder().id(1L).build())
            .build();

    @Test
    void register_success() throws Exception {
        Mockito.when(transactionService.purchase(givenTransactionRequest))
                .thenReturn(expectedTransactionResponse);
        Mockito.when(messageUtil.get(MessageKeyEnum.SUCCESS_PURCHASE))
                .thenReturn("Successfully purchase book");

        mockMvc.perform(post("/transaction/purchase")
                        .contentType(MediaType.APPLICATION_JSON.toString())
                        .content(objectMapper.writeValueAsString(givenTransactionRequest)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.data.id").value(expectedTransactionResponse.getId()))
                .andExpect(jsonPath("$.data.userProfile.id").value(expectedTransactionResponse.getUserProfile().getId()))
                .andExpect(jsonPath("$.data.bookDetail.id").value(expectedTransactionResponse.getBookDetail().getId()))
                .andExpect(jsonPath("$.message").value("Successfully purchase book"));
    }

    @Test
    void find_all_success() throws Exception {
        Mockito.when(transactionService.history(1L))
                .thenReturn(List.of(expectedTransactionResponse));
        Mockito.when(messageUtil.get(MessageKeyEnum.SUCCESS_RETRIEVE_HISTORY))
                .thenReturn("Successfully retrieve transaction history");

        mockMvc.perform(get("/transaction/history")
                        .contentType(MediaType.APPLICATION_JSON.toString())
                        .param("userId", String.valueOf(1)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.data", hasSize(1)))
                .andExpect(jsonPath("$.data[0].id").value(expectedTransactionResponse.getId()))
                .andExpect(jsonPath("$.message").value("Successfully retrieve transaction history"));
    }

}
