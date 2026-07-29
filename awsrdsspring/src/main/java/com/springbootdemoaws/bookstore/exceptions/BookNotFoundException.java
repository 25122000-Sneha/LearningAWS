package com.springbootdemoaws.bookstore.exceptions;

public class BookNotFoundException extends RuntimeException{
    public BookNotFoundException(String str){
        super(str);
    }
}
