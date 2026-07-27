package com.library.service;

import com.library.repository.BookRepository;

public class BookService {

    private final BookRepository bookRepository;
    private String libraryName;

    // Constructor injection — required dependency
    public BookService(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
        System.out.println("BookService created via constructor injection");
    }

    // Setter injection — optional configuration
    public void setLibraryName(String libraryName) {
        this.libraryName = libraryName;
        System.out.println("Library name set via setter injection: " + libraryName);
    }

    public void registerBook(String title) {
        System.out.println("BookService (" + libraryName + "): registering book -> " + title);
        bookRepository.addBook(title);
    }
}