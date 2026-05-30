package com.example.springdemo.service;

import com.example.springdemo.dto.AuthorRequest;
import com.example.springdemo.dto.AuthorResponse;
import com.example.springdemo.exception.ResourceNotFoundException;
import com.example.springdemo.model.Author;
import com.example.springdemo.repository.AuthorRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class AuthorService {

    private final AuthorRepository authorRepository;

    public AuthorService(AuthorRepository authorRepository) {
        this.authorRepository = authorRepository;
    }

    public List<AuthorResponse> findAll() {
        return authorRepository.findAll().stream()
                .map(this::toResponse)
                .toList();
    }

    public AuthorResponse findById(Long id) {
        return toResponse(getAuthor(id));
    }

    public AuthorResponse create(AuthorRequest request) {
        Author author = new Author(request.name(), request.email());
        return toResponse(authorRepository.save(author));
    }

    public AuthorResponse update(Long id, AuthorRequest request) {
        Author author = getAuthor(id);
        author.setName(request.name());
        author.setEmail(request.email());
        return toResponse(authorRepository.save(author));
    }

    public void delete(Long id) {
        Author author = getAuthor(id);
        authorRepository.delete(author);
    }

    public Author getAuthor(Long id) {
        return authorRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Author not found with id: " + id));
    }

    private AuthorResponse toResponse(Author author) {
        return new AuthorResponse(
                author.getId(),
                author.getName(),
                author.getEmail(),
                author.getBooks().size()
        );
    }
}
