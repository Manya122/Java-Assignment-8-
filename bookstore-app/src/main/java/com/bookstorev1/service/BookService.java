package com.bookstorev1.service;

import com.bookstorev1.dao.BookDao;
import com.bookstorev1.entity.Book;
import com.bookstorev1.exception.ServiceException;

import java.util.List;

public class BookService {

    private BookDao bookDao;

    public BookService(BookDao bookDao) {
        this.bookDao = bookDao;
    }

    public Book addBook(Book book) throws Exception {

        if (book.getTitle() == null || book.getTitle().isBlank())
            throw new ServiceException("Title cannot be empty");

        if (book.getPrice() <= 0)
            throw new ServiceException("Price must be greater than zero");

        return bookDao.addBook(book);
    }

    public List<Book> getAllBooks() throws Exception {
        return bookDao.getAllBooks();
    }

    public Book getBookById(int id) throws Exception {

        Book book = bookDao.getBookById(id);

        if (book == null)
            throw new ServiceException("Book not found");

        return book;
    }

    public void updateBook(int id, Book book) throws Exception {
        addBook(book);
        bookDao.updateBook(id, book);
    }

    public void deleteBook(int id) throws Exception {
        bookDao.deleteBook(id);
    }
}
