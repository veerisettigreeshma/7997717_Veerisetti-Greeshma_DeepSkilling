package com.library.repository;

import org.springframework.stereotype.Repository;

@Repository
public class BookRepository {

    public void addBook(String title) {
        System.out.println("BookRepository: saving book to database -> " + title);
    }
}