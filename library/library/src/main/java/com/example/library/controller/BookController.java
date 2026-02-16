package com.example.library.controller;

import org.springframework.web.bind.annotation.*;
import java.util.List;

import com.example.library.service.BookService;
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

}
