package com.example.library.controller;

import org.springframework.web.bind.annotation.*;
import java.util.List;

import com.example.library.service.BookService;

import jakarta.validation.Valid;

import com.example.library.model.Book;


@RestController
@RequestMapping("/books")

public class BookController {
    private final BookService bookService;

    public BookController(BookService bookService) {
        this.bookService = bookService;
    }

    @GetMapping
    public List<Book> getAllBooks() {
        return bookService.getAllBooks();
    }


    @PostMapping
    public Book createBook(@Valid@RequestBody Book book){
        return bookService.createBook(book);
    }

    @PostMapping("/borrow/{id}")
    public Book borrowBook(@PathVariable("id") long bookId) {
        return bookService.borrowBook(bookId);
    }
    
}
