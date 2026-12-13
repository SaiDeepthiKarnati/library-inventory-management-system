package com.library.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.library.dao.BookDAO;
import com.library.entity.Book;

@Service
public class BookService {

    @Autowired
    private BookDAO bookDAO;

    @Transactional
    public void addBook(Book book) {
        bookDAO.addBook(book);
    }

    @Transactional(readOnly = true)
    public List<Book> getAllBooks() {
        return bookDAO.getAllBooks();
    }

    @Transactional(readOnly = true)
    public Book getBookById(int id) {
        return bookDAO.getBookById(id);
    }

    @Transactional
    public boolean updateBook(Book book) {
        return bookDAO.updateBook(book);
    }

    @Transactional
    public boolean deleteBook(int id) {
        return bookDAO.deleteBook(id);
    }

    @Transactional(readOnly = true)
    public List<Book> searchBooks(String title) {
        return bookDAO.searchBooks(title);
    }
}
