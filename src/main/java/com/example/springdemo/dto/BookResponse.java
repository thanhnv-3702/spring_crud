package com.example.springdemo.dto;

public record BookResponse(
        Long id,
        String title,
        String isbn,
        Long authorId,
        String authorName
) {
}
