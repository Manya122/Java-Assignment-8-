package com.bookstorev1.dao;

import com.bookstorev1.entity.Book;
import com.bookstorev1.exception.DaoException;
import com.bookstorev1.util.DBUtil;

import java.sql.*;
import java.util.*;

public class BookDaoJdbcImp implements BookDao {

    @Override
    public Book addBook(Book book) throws DaoException {

        String sql = "INSERT INTO books (isbn, title, author, price) VALUES (?, ?, ?, ?)";

        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            ps.setString(1, book.getIsbn());
            ps.setString(2, book.getTitle());
            ps.setString(3, book.getAuthor());
            ps.setDouble(4, book.getPrice());

            ps.executeUpdate();

            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) {
                    book.setId(rs.getInt(1));
                }
            }

            return book;

        } catch (SQLException e) {
            throw new DaoException("Error adding book", e);
        }
    }

    @Override
    public List<Book> getAllBooks() throws DaoException {

        String sql = "SELECT * FROM books";
        List<Book> list = new ArrayList<>();

        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                list.add(new Book(
                        rs.getInt("id"),
                        rs.getString("isbn"),
                        rs.getString("title"),
                        rs.getString("author"),
                        rs.getDouble("price")
                ));
            }

        } catch (SQLException e) {
            throw new DaoException("Error fetching books", e);
        }

        return list;
    }

    @Override
    public Book getBookById(int id) throws DaoException {

        String sql = "SELECT * FROM books WHERE id=?";

        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new Book(
                            rs.getInt("id"),
                            rs.getString("isbn"),
                            rs.getString("title"),
                            rs.getString("author"),
                            rs.getDouble("price")
                    );
                }
            }

        } catch (SQLException e) {
            throw new DaoException("Error fetching book", e);
        }

        return null;
    }

    @Override
    public void updateBook(int id, Book book) throws DaoException {

        String sql = "UPDATE books SET isbn=?, title=?, author=?, price=? WHERE id=?";

        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, book.getIsbn());
            ps.setString(2, book.getTitle());
            ps.setString(3, book.getAuthor());
            ps.setDouble(4, book.getPrice());
            ps.setInt(5, id);

            ps.executeUpdate();

        } catch (SQLException e) {
            throw new DaoException("Error updating book", e);
        }
    }

    @Override
    public void deleteBook(int id) throws DaoException {

        String sql = "DELETE FROM books WHERE id=?";

        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            ps.executeUpdate();

        } catch (SQLException e) {
            throw new DaoException("Error deleting book", e);
        }
    }
}

