package com.demo.books.controller;

import com.demo.books.dto.request.BookRequestDto;
import com.demo.books.dto.response.BookDetailResponseDto;
import com.demo.books.enums.MessageKeyEnum;
import com.demo.books.service.BooksService;
import com.demo.books.utils.MessageUtil;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.MediaType;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

import static org.hamcrest.Matchers.hasSize;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(BooksController.class)
class BooksControllerTest {

    @Autowired
    MockMvc mockMvc;

    @MockitoBean
    BooksService booksService;

    @MockitoBean
    MessageUtil messageUtil;

    @Autowired
    ObjectMapper objectMapper;

    BookDetailResponseDto expectedBookDetail = BookDetailResponseDto.builder()
            .id(1L)
            .title("Book 1")
            .author("Author 1")
            .publisher("Publisher 1")
            .publishedDate(LocalDate.now())
            .price(BigDecimal.valueOf(1200000L))
            .pages(100)
            .language("English")
            .description("Description 1")
            .build();

    BookRequestDto givenBookRequest = BookRequestDto.builder()
            .title("Book 1")
            .author("Author 1")
            .publisher("Publisher 1")
            .publishedDate(LocalDate.now())
            .price(BigDecimal.valueOf(1200000L))
            .pages(100)
            .language("English")
            .description("Description 1")
            .build();

    @Test
    void find_all_success() throws Exception {
        Mockito.when(booksService.findAll())
                .thenReturn(List.of(expectedBookDetail));
        Mockito.when(messageUtil.get(MessageKeyEnum.SUCCESS_RETRIEVE_BOOKS))
                .thenReturn("Successfully retrieve books");

        mockMvc.perform(get("/books")
                        .contentType(MediaType.APPLICATION_JSON.toString()))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.data", hasSize(1)))
                .andExpect(jsonPath("$.data[0].id").value(expectedBookDetail.getId()))
                .andExpect(jsonPath("$.message").value("Successfully retrieve books"));
    }

    @Test
    void create_success() throws Exception {
        Mockito.when(booksService.create(givenBookRequest))
                .thenReturn(expectedBookDetail);
        Mockito.when(messageUtil.get(MessageKeyEnum.SUCCESS_CREATE_BOOKS))
                .thenReturn("Successfully create new book");

        mockMvc.perform(post("/books")
                        .contentType(MediaType.APPLICATION_JSON.toString())
                        .content(objectMapper.writeValueAsString(givenBookRequest)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.data.id").value(expectedBookDetail.getId()))
                .andExpect(jsonPath("$.message").value("Successfully create new book"));
    }

    @Test
    void update_success() throws Exception {
        Mockito.when(booksService.update(1L, givenBookRequest))
                .thenReturn(expectedBookDetail);
        Mockito.when(messageUtil.get(MessageKeyEnum.SUCCESS_UPDATE_BOOKS))
                .thenReturn("Successfully update book");

        mockMvc.perform(put("/books/1")
                        .contentType(MediaType.APPLICATION_JSON.toString())
                        .content(objectMapper.writeValueAsString(givenBookRequest)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.data.id").value(expectedBookDetail.getId()))
                .andExpect(jsonPath("$.message").value("Successfully update book"));
    }

    @Test
    void delete_success() throws Exception {
        Mockito.when(messageUtil.get(MessageKeyEnum.SUCCESS_DELETE_BOOKS))
                .thenReturn("Successfully delete book");

        mockMvc.perform(delete("/books/1")
                        .contentType(MediaType.APPLICATION_JSON.toString()))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.message").value("Successfully delete book"));
    }
}
