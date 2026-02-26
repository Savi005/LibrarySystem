package com.example.library.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

import javax.management.RuntimeErrorException;

import com.example.library.repository.BookRepository;
import com.example.library.dto.BookRequestDTO;
import com.example.library.dto.BookResponseDTO;
import com.example.library.exception.BookNotAvailableException;
import com.example.library.model.Book;

@Service
public class BookService {
    private final BookRepository bookRepository;

    public BookService(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }

    public List<BookResponseDTO> getAllBooks() {

        return bookRepository.findAll()
                .stream()
                .map(book -> new BookResponseDTO(
                        book.getId(),
                        book.getTitle(),
                        book.getStock()))
                .toList();
    }

    // in this method it creates an objcet affliated with "Book" class and save the
    // object call "book" afer that it saves the data to repo
    public BookResponseDTO createBook(BookRequestDTO dto) {

        Book book = new Book();
        book.setTitle(dto.getTitle());
        book.setStock(dto.getStock());

        Book saved = bookRepository.save(book);

        return new BookResponseDTO(
                saved.getId(),
                saved.getTitle(),
                saved.getStock());
    }

    @Transactional
    public BookResponseDTO borrowBook(Long id) {

        Book book = bookRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Book not found"));

        if (book.getStock() <= 0) {
            throw new RuntimeException("Book out of stock");
        }

        book.setStock(book.getStock() - 1);

        Book saved = bookRepository.save(book);

        return new BookResponseDTO(
                saved.getId(),
                saved.getTitle(),
                saved.getStock());
    }

    @Transactional
    public BookResponseDTO updateBook(long bookId, BookRequestDTO dto) {

        Book book = bookRepository.findById(bookId)
                .orElseThrow(() -> new RuntimeException("Book not found"));

        book.setTitle(dto.getTitle());
        book.setStock(dto.getStock());

        Book saved = bookRepository.save(book);

        return new BookResponseDTO(
                saved.getId(),
                saved.getTitle(),
                saved.getStock());
    }

    @Transactional

    public void deleteBook(long id) {
        if (!bookRepository.existsById(id)) {
            throw new RuntimeException("Book not found");
        }
        bookRepository.deleteById(id);

    }

 @Transactional
public BookResponseDTO returnBook(long id) {

    Book book = bookRepository.findById(id)
        .orElseThrow(() -> new RuntimeException("Book not found"));

    book.setStock(book.getStock() + 1);

    Book saved = bookRepository.save(book);

    return new BookResponseDTO(
        saved.getId(),
        saved.getTitle(),
        saved.getStock()
    );
}
}
