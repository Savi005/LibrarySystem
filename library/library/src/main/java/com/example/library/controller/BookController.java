package com.example.library.controller;

import org.springframework.web.bind.annotation.*;
import java.util.List;

import com.example.library.service.BookService;

import jakarta.validation.Valid;

import com.example.library.dto.BookRequestDTO;
import com.example.library.dto.BookResponseDTO;
import com.example.library.model.Book;

@RestController
@RequestMapping("/books")

public class BookController {
    private final BookService bookService;

    public BookController(BookService bookService) {
        this.bookService = bookService;
    }

    @GetMapping
    public List<BookResponseDTO> getAllBooks() {
        return bookService.getAllBooks();
    }

    @PostMapping
    public BookResponseDTO createBook(@Valid @RequestBody BookRequestDTO dto) {
        return bookService.createBook(dto);
    }

    @PostMapping("/borrow/{id}")
    public BookResponseDTO borrowBook(@PathVariable("id") long bookId) {
        return bookService.borrowBook(bookId);
    }

    @PutMapping("/update/{id}")
    public BookResponseDTO updateBook(
            @PathVariable("id") long bookId,
            @Valid @RequestBody BookRequestDTO dto) {

        return bookService.updateBook(bookId, dto);
    }

    @DeleteMapping("/delete/{id}")
    public void deleteBook(@PathVariable("id") long bookId) {
        bookService.deleteBook(bookId);
    }

    @PostMapping("/return/{id}")
    public BookResponseDTO returnBook(@PathVariable("id") long id) {
        return bookService.returnBook(id);
    }
}
