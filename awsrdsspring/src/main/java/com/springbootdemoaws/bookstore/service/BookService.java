package com.springbootdemoaws.bookstore.service;

import java.util.List;

import com.springbootdemoaws.bookstore.entity.Book;

public interface BookService {
    public Book addBook(Book book);
    public List<Book> getAllBooks();
    public Book getBookById(Long id);
    
} 