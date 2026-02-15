package com.bookstorev1.service;

import com.bookstorev1.dao.BookDao;
import com.bookstorev1.entity.Book;
import com.bookstorev1.exception.DaoException;
import com.bookstorev1.exception.ServiceException;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class BookServiceTest {

    @Mock
    private BookDao bookDao;

    @InjectMocks
    private BookService bookService;

    private Book validBook;

    @BeforeEach
    void setUp() {
        validBook = new Book("111", "Clean Code", "Robert Martin", 500);
    }

    // ---------------- ADD BOOK TESTS ----------------

    @Test
    void shouldAddBookSuccessfully() throws Exception {

        when(bookDao.addBook(validBook)).thenReturn(validBook);

        Book result = bookService.addBook(validBook);

        assertNotNull(result);
        assertEquals("Clean Code", result.getTitle());
        verify(bookDao, times(1)).addBook(validBook);
    }

    @Test
    void shouldThrowExceptionWhenTitleIsEmpty() {

        Book book = new Book("111", "", "Author", 500);

        assertThrows(ServiceException.class,
                () -> bookService.addBook(book));

        verifyNoInteractions(bookDao);
    }

    @Test
    void shouldThrowExceptionWhenTitleIsNull() {

        Book book = new Book("111", null, "Author", 500);

        assertThrows(ServiceException.class,
                () -> bookService.addBook(book));

        verifyNoInteractions(bookDao);
    }

    @Test
    void shouldThrowExceptionWhenPriceIsNegative() {

        Book book = new Book("111", "Java", "Author", -10);

        assertThrows(ServiceException.class,
                () -> bookService.addBook(book));

        verifyNoInteractions(bookDao);
    }

    // ---------------- GET BOOK TESTS ----------------

    @Test
    void shouldReturnBookWhenValidId() throws Exception {

        when(bookDao.getBookById(1)).thenReturn(validBook);

        Book result = bookService.getBookById(1);

        assertNotNull(result);
        assertEquals("Clean Code", result.getTitle());
        verify(bookDao).getBookById(1);
    }

    @Test
    void shouldThrowExceptionWhenBookNotFound() throws DaoException {

        when(bookDao.getBookById(1)).thenReturn(null);

        assertThrows(ServiceException.class,
                () -> bookService.getBookById(1));

        verify(bookDao).getBookById(1);
    }

    // ---------------- DELETE TESTS ----------------

    @Test
    void shouldDeleteBookSuccessfully() throws Exception {

        doNothing().when(bookDao).deleteBook(1);

        bookService.deleteBook(1);

        verify(bookDao, times(1)).deleteBook(1);
    }

    // ---------------- UPDATE TESTS ----------------

    @Test
    void shouldUpdateBookSuccessfully() throws Exception {

        doNothing().when(bookDao).updateBook(1, validBook);

        bookService.updateBook(1, validBook);

        verify(bookDao).updateBook(1, validBook);
    }

    // ---------------- GET ALL TESTS ----------------

    @Test
    void shouldReturnAllBooks() throws Exception {

        List<Book> books = Collections.singletonList(validBook);

        when(bookDao.getAllBooks()).thenReturn(books);

        List<Book> result = bookService.getAllBooks();

        assertEquals(1, result.size());
        verify(bookDao).getAllBooks();
    }

    @Test
    void shouldReturnEmptyListWhenNoBooksExist() throws Exception {

        when(bookDao.getAllBooks()).thenReturn(Collections.emptyList());

        List<Book> result = bookService.getAllBooks();

        assertTrue(result.isEmpty());
        verify(bookDao).getAllBooks();
    }
}
