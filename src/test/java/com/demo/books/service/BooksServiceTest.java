package com.demo.books.service;

import com.demo.books.dto.request.BookRequestDto;
import com.demo.books.dto.response.BookDetailResponseDto;
import com.demo.books.entity.Books;
import com.demo.books.enums.MessageKeyEnum;
import com.demo.books.repository.BooksRepository;
import com.demo.books.utils.MessageUtil;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.modelmapper.ModelMapper;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

class BooksServiceTest {

    @Mock
    BooksRepository booksRepository;

    @Mock
    private ModelMapper modelMapper;

    @Mock
    MessageUtil messageUtil;

    @InjectMocks
    BooksServiceImpl booksService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    // Arrange
    Books expectedBook = Books.builder()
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
            .title("New Book")
            .author("Author 1")
            .publisher("Publisher 1")
            .publishedDate(LocalDate.now())
            .price(BigDecimal.valueOf(1200000L))
            .pages(100)
            .language("English")
            .description("Description 1")
            .build();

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

    @Test
    void findAll_success() {
        when(booksRepository.findAll()).thenReturn(List.of(expectedBook));
        when(modelMapper.map(expectedBook, BookDetailResponseDto.class)).thenReturn(expectedBookDetail);

        List<BookDetailResponseDto> result = booksService.findAll();

        assertEquals(1, result.size());
        assertEquals("Book 1", result.getFirst().getTitle());
    }

    @Test
    void create_success() {
        expectedBook.setTitle("New Book");
        expectedBookDetail.setTitle("New Book");

        when(modelMapper.map(givenBookRequest, Books.class)).thenReturn(expectedBook);
        when(booksRepository.save(expectedBook)).thenReturn(expectedBook);
        when(modelMapper.map(expectedBook, BookDetailResponseDto.class)).thenReturn(expectedBookDetail);

        BookDetailResponseDto result = booksService.create(givenBookRequest);

        assertEquals("New Book", result.getTitle());
        verify(booksRepository).save(expectedBook);
    }

    @Test
    void update_success() {
        Long id = 1L;
        givenBookRequest.setTitle("Updated Book");

        expectedBook.setTitle("Updated Book");
        expectedBookDetail.setTitle("Updated Book");

        when(booksRepository.findById(id)).thenReturn(Optional.of(expectedBook));
        when(modelMapper.map(givenBookRequest, Books.class)).thenReturn(expectedBook);
        when(booksRepository.save(expectedBook)).thenReturn(expectedBook);
        when(modelMapper.map(expectedBook, BookDetailResponseDto.class)).thenReturn(expectedBookDetail);

        BookDetailResponseDto result = booksService.update(id, givenBookRequest);

        assertEquals("Updated Book", result.getTitle());
        verify(booksRepository).save(expectedBook);
    }

    @Test
    void update_notFound_shouldThrowException() {
        Long id = 99L;
        when(booksRepository.findById(id)).thenReturn(Optional.empty());
        when(messageUtil.get(MessageKeyEnum.ERROR_BOOK_NOT_FOUND))
                .thenReturn("Book not found");

        ResponseStatusException ex = assertThrows(ResponseStatusException.class,
                () -> booksService.update(id, givenBookRequest));

        assertEquals(HttpStatus.NOT_FOUND, ex.getStatusCode());
    }

    @Test
    void delete_success() {
        Long id = 1L;
        when(booksRepository.findById(id)).thenReturn(Optional.of(expectedBook));

        booksService.delete(id);

        verify(booksRepository).delete(expectedBook);
    }

    @Test
    void delete_notFound_shouldThrowException() {
        Long id = 99L;
        when(booksRepository.findById(id)).thenReturn(Optional.empty());
        when(messageUtil.get(MessageKeyEnum.ERROR_BOOK_NOT_FOUND))
                .thenReturn("Book not found");

        ResponseStatusException ex = assertThrows(ResponseStatusException.class,
                () -> booksService.delete(id));

        assertEquals(HttpStatus.NOT_FOUND, ex.getStatusCode());
    }

}
