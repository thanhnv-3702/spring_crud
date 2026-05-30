package com.example.springdemo.service;

import com.example.springdemo.dto.BookRequest;
import com.example.springdemo.dto.BookResponse;
import com.example.springdemo.exception.ResourceNotFoundException;
import com.example.springdemo.model.Author;
import com.example.springdemo.model.Book;
import com.example.springdemo.repository.BookRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class BookService {

    private final BookRepository bookRepository;
    private final AuthorService authorService;

    public BookService(BookRepository bookRepository, AuthorService authorService) {
        this.bookRepository = bookRepository;
        this.authorService = authorService;
    }

    public List<BookResponse> findAll() {
        return bookRepository.findAll().stream()
                .map(this::toResponse)
                .toList();
    }

    public BookResponse findById(Long id) {
        return toResponse(getBook(id));
    }

    public List<BookResponse> findByAuthorId(Long authorId) {
        authorService.getAuthor(authorId);
        return bookRepository.findByAuthorId(authorId).stream()
                .map(this::toResponse)
                .toList();
    }

    public BookResponse create(BookRequest request) {
        Author author = authorService.getAuthor(request.authorId());
        Book book = new Book(request.title(), request.isbn(), author);
        author.addBook(book);
        return toResponse(bookRepository.save(book));
    }

    public BookResponse update(Long id, BookRequest request) {
        Book book = getBook(id);
        Author author = authorService.getAuthor(request.authorId());

        if (!book.getAuthor().getId().equals(author.getId())) {
            book.getAuthor().removeBook(book);
            author.addBook(book);
        }

        book.setTitle(request.title());
        book.setIsbn(request.isbn());
        return toResponse(bookRepository.save(book));
    }

    public void delete(Long id) {
        Book book = getBook(id);
        book.getAuthor().removeBook(book);
        bookRepository.delete(book);
    }

    private Book getBook(Long id) {
        return bookRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Book not found with id: " + id));
    }

    private BookResponse toResponse(Book book) {
        return new BookResponse(
                book.getId(),
                book.getTitle(),
                book.getIsbn(),
                book.getAuthor().getId(),
                book.getAuthor().getName()
        );
    }
}
