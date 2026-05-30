package com.example.springdemo.dto;

public record AuthorResponse(
        Long id,
        String name,
        String email,
        int bookCount
) {
}
