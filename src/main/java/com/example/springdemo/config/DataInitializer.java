package com.example.springdemo.config;

import com.example.springdemo.model.Author;
import com.example.springdemo.model.Book;
import com.example.springdemo.repository.AuthorRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DataInitializer {

    @Bean
    CommandLineRunner seedData(AuthorRepository authorRepository) {
        return args -> {
            Author author1 = new Author("Nguyen Van A", "nguyenvana@example.com");
            author1.addBook(new Book("Spring Boot in Action", "978-1617292545", author1));
            author1.addBook(new Book("Clean Code", "978-0132350884", author1));

            Author author2 = new Author("Tran Thi B", "tranthib@example.com");
            author2.addBook(new Book("Effective Java", "978-0134685991", author2));

            authorRepository.save(author1);
            authorRepository.save(author2);
        };
    }
}
