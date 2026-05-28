package org.example.it211_ss13_ktdg.service;
import org.example.it211_ss13_ktdg.entity.Book;
import org.example.it211_ss13_ktdg.exception.BookNotFoundException;
import org.example.it211_ss13_ktdg.repository.BookRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.Arrays;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class BookServiceTest {

    @Mock
    private BookRepository bookRepository;

    @InjectMocks
    private BookService bookService;

    private Book book;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);

        book = new Book(
                1L,
                "Java",
                "John",
                "Programming",
                10
        );
    }

    @Test
    void getAllBooks_returnList() {

        when(bookRepository.findAll())
                .thenReturn(Arrays.asList(book, book));

        assertEquals(2, bookService.getAllBooks().size());
    }

    @Test
    void getBookById_found() {

        when(bookRepository.findById(1L))
                .thenReturn(Optional.of(book));

        Book result = bookService.getBookById(1L);

        assertEquals("Java", result.getTitle());
    }

    @Test
    void getBookById_notFound() {

        when(bookRepository.findById(1L))
                .thenReturn(Optional.empty());

        assertThrows(
                BookNotFoundException.class,
                () -> bookService.getBookById(1L)
        );
    }

    @Test
    void createBook_success() {

        when(bookRepository.save(book))
                .thenReturn(book);

        Book result = bookService.createBook(book);

        assertEquals(book, result);

        verify(bookRepository, times(1))
                .save(book);
    }

    @Test
    void deleteBook_notFound() {

        when(bookRepository.findById(1L))
                .thenReturn(Optional.empty());

        assertThrows(
                BookNotFoundException.class,
                () -> bookService.deleteBook(1L)
        );

        verify(bookRepository, never())
                .delete(any());
    }
}