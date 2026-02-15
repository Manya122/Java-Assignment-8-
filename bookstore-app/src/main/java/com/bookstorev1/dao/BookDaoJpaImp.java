package com.bookstorev1.dao;

import com.bookstorev1.entity.Book;
import com.bookstorev1.exception.DaoException;
import com.bookstorev1.util.JpaUtil;

import jakarta.persistence.*;
import java.util.List;

public class BookDaoJpaImp implements BookDao {

    @Override
    public Book addBook(Book book) throws DaoException {

        EntityManager em = JpaUtil.getEntityManager();

        try {
            em.getTransaction().begin();
            em.persist(book);
            em.getTransaction().commit();
            return book;
        } catch (Exception e) {
            em.getTransaction().rollback();
            throw new DaoException("Error adding book", e);
        } finally {
            em.close();
        }
    }

    @Override
    public List<Book> getAllBooks() throws DaoException {

        EntityManager em = JpaUtil.getEntityManager();

        try {
            return em.createQuery("FROM Book", Book.class).getResultList();
        } catch (Exception e) {
            throw new DaoException("Error fetching books", e);
        } finally {
            em.close();
        }
    }

    @Override
    public Book getBookById(int id) throws DaoException {

        EntityManager em = JpaUtil.getEntityManager();

        try {
            return em.find(Book.class, id);
        } catch (Exception e) {
            throw new DaoException("Error fetching book", e);
        } finally {
            em.close();
        }
    }

    @Override
    public void updateBook(int id, Book book) throws DaoException {

        EntityManager em = JpaUtil.getEntityManager();

        try {
            em.getTransaction().begin();
            Book existing = em.find(Book.class, id);
            if (existing != null) {
                existing.setTitle(book.getTitle());
                existing.setAuthor(book.getAuthor());
                existing.setIsbn(book.getIsbn());
                existing.setPrice(book.getPrice());
            }
            em.getTransaction().commit();
        } catch (Exception e) {
            em.getTransaction().rollback();
            throw new DaoException("Error updating book", e);
        } finally {
            em.close();
        }
    }

    @Override
    public void deleteBook(int id) throws DaoException {

        EntityManager em = JpaUtil.getEntityManager();

        try {
            em.getTransaction().begin();
            Book book = em.find(Book.class, id);
            if (book != null) {
                em.remove(book);
            }
            em.getTransaction().commit();
        } catch (Exception e) {
            em.getTransaction().rollback();
            throw new DaoException("Error deleting book", e);
        } finally {
            em.close();
        }
    }
}
