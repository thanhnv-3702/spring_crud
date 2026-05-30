package com.example.springdemo.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record BookRequest(
        @NotBlank String title,
        String isbn,
        @NotNull Long authorId
) {
}
