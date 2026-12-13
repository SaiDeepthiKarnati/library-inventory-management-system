package com.library.main;

import java.util.List;
import java.util.Scanner;

import org.springframework.context.support.ClassPathXmlApplicationContext;

import com.library.entity.Book;
import com.library.service.BookService;

public class LibraryMain {

    public static void main(String[] args) {

        try (ClassPathXmlApplicationContext context = new ClassPathXmlApplicationContext("applicationContext.xml")) {

            BookService service = context.getBean(BookService.class);

            Scanner sc = new Scanner(System.in);

            while (true) {

                System.out.println("\n===== LIBRARY INVENTORY SYSTEM =====");
                System.out.println("1. Add Book");
                System.out.println("2. View All Books");
                System.out.println("3. Search Book By ID");
                System.out.println("4. Update Book");
                System.out.println("5. Delete Book");
                System.out.println("6. Search Book By Title");
                System.out.println("7. Exit");

                System.out.print("Enter your choice: ");
                int choice = sc.nextInt();
                sc.nextLine();

                switch (choice) {

                    case 1:
                        System.out.print("Enter Book Title: ");
                        String title = sc.nextLine();

                        System.out.print("Enter Author: ");
                        String author = sc.nextLine();

                        System.out.print("Enter Category: ");
                        String category = sc.nextLine();

                        System.out.print("Enter Price: ");
                        double price = sc.nextDouble();

                        System.out.print("Enter Quantity: ");
                        int quantity = sc.nextInt();

                        if (price < 0 || quantity < 0) {
                            System.out.println("Price and quantity cannot be negative.");
                            break;
                        }

                        Book book = new Book(title, author, category, price, quantity);

                        service.addBook(book);

                        System.out.println("Book added successfully!");
                        break;

                    case 2:
                        List<Book> books = service.getAllBooks();

                        if (books.isEmpty()) {
                            System.out.println("No books available.");
                        } else {
                            for (Book b : books) {
                                System.out.println(b);
                            }
                        }
                        break;

                    case 3:
                        System.out.print("Enter Book ID: ");
                        int searchId = sc.nextInt();

                        Book found = service.getBookById(searchId);

                        if (found != null) {
                            System.out.println(found);
                        } else {
                            System.out.println("Book not found!");
                        }
                        break;

                    case 4:
                        System.out.print("Enter Book ID to update: ");
                        int updateId = sc.nextInt();
                        sc.nextLine();

                        System.out.print("Enter New Title: ");
                        String newTitle = sc.nextLine();

                        System.out.print("Enter New Author: ");
                        String newAuthor = sc.nextLine();

                        System.out.print("Enter New Category: ");
                        String newCategory = sc.nextLine();

                        System.out.print("Enter New Price: ");
                        double newPrice = sc.nextDouble();

                        System.out.print("Enter New Quantity: ");
                        int newQuantity = sc.nextInt();

                        if (newPrice < 0 || newQuantity < 0) {
                            System.out.println( "Price and quantity cannot be negative.");
                            break;
                        }

                        Book updatedBook = new Book(newTitle, newAuthor, newCategory, newPrice, newQuantity);

                        updatedBook.setId(updateId);

                        boolean updated = service.updateBook(updatedBook);

                        if (updated) {
                            System.out.println("Book updated successfully!");
                        } else {
                            System.out.println("Book not found!");
                        }
                        break;

                    case 5:
                        System.out.print("Enter Book ID to delete: ");
                        int deleteId = sc.nextInt();

                        boolean deleted = service.deleteBook(deleteId);

                        if (deleted) {
                            System.out.println("Book deleted successfully!");
                        } else {
                            System.out.println("Book not found!");
                        }
                        break;

                    case 6:
                        System.out.print("Enter Book Title: ");
                        String searchTitle = sc.nextLine();

                        List<Book> result = service.searchBooks(searchTitle);

                        if (result.isEmpty()) {
                            System.out.println("No matching books found.");
                        } else {
                            for (Book b : result) {
                                System.out.println(b);
                            }
                        }
                        break;

                    case 7:
                        System.out.println("Thank you for using Library System!");
                        return;

                    default:
                        System.out.println("Invalid choice!");
                }
            }
        }
    }
}
