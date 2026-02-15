package com.bookstorev1.presentation;

import com.bookstorev1.dao.BookDaoJdbcImp;
import com.bookstorev1.dao.BookDaoJpaImp;
import com.bookstorev1.entity.Book;
import com.bookstorev1.service.BookService;

import java.util.List;
import java.util.Scanner;

public class BookStoreApp {

    public static void main(String[] args) {

        BookService service =
                new BookService(new BookDaoJdbcImp());
        // For JPA:
//         BookService service =
//                 new BookService(new BookDaoJpaImp());

        Scanner sc = new Scanner(System.in);

        while (true) {

            System.out.println("\n==== Book Store ====");
            System.out.println("1. Add Book");
            System.out.println("2. List Books");
            System.out.println("3. Find Book");
            System.out.println("4. Delete Book");
            System.out.println("5. Exit");

            int choice = sc.nextInt();
            sc.nextLine();

            try {
                switch (choice) {

                    case 1:
                        System.out.print("ISBN: ");
                        String isbn = sc.nextLine();

                        System.out.print("Title: ");
                        String title = sc.nextLine();

                        System.out.print("Author: ");
                        String author = sc.nextLine();

                        System.out.print("Price: ");
                        double price = sc.nextDouble();

                        service.addBook(new Book(isbn, title, author, price));
                        System.out.println("Book Added Successfully!");
                        break;

                    case 2:
                        List<Book> books = service.getAllBooks();
                        books.forEach(b ->
                                System.out.println(b.getId() + " - " + b.getTitle()));
                        break;

                    case 3:
                        System.out.print("Enter ID: ");
                        int id = sc.nextInt();
                        Book book = service.getBookById(id);
                        System.out.println(book.getTitle());
                        break;

                    case 4:
                        System.out.print("Enter ID: ");
                        int deleteId = sc.nextInt();
                        service.deleteBook(deleteId);
                        System.out.println("Book Deleted");
                        break;

                    case 5:
                        System.exit(0);
                }

            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }
}
