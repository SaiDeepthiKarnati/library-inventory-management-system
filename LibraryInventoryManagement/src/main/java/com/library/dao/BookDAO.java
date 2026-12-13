package com.library.dao;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.library.entity.Book;

@Repository
public class BookDAO {

    @Autowired
    private SessionFactory sessionFactory;

    public void addBook(Book book) {
        sessionFactory.getCurrentSession().persist(book);
    }

    public List<Book> getAllBooks() {
        Session session = sessionFactory.getCurrentSession();

        return session.createQuery( "FROM Book", Book.class).getResultList();
    }

    public Book getBookById(int id) {
        return sessionFactory.getCurrentSession().get(Book.class, id);
    }

    public boolean updateBook(Book updatedBook) {

        Session session = sessionFactory.getCurrentSession();

        Book existingBook = session.get(Book.class, updatedBook.getId());

        if (existingBook == null) {
            return false;
        }

        existingBook.setTitle(updatedBook.getTitle());
        existingBook.setAuthor(updatedBook.getAuthor());
        existingBook.setCategory(updatedBook.getCategory());
        existingBook.setPrice(updatedBook.getPrice());
        existingBook.setQuantity(updatedBook.getQuantity());

        return true;
    }

    public boolean deleteBook(int id) {

        Session session = sessionFactory.getCurrentSession();

        Book book = session.get(Book.class, id);

        if (book == null) {
            return false;
        }

        session.remove(book);
        return true;
    }

    public List<Book> searchBooks(String title) {

        return sessionFactory.getCurrentSession().createQuery("FROM Book WHERE title LIKE :title", Book.class).setParameter("title", "%" + title + "%").getResultList();
    }
}
