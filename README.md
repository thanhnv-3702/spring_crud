# Spring Boot CRUD Example

Ví dụ Spring Boot với **2 model** (`Author`, `Book`), quan hệ **One-to-Many**, và đầy đủ **CRUD** qua REST API.

## Quan hệ bảng

```
authors (1) ──────< books (N)
   id                  id
   name                title
   email               isbn
                       author_id (FK)
```

- Một **Author** có nhiều **Book**
- Một **Book** thuộc về một **Author**

## Công nghệ

- Spring Boot 3.4
- Spring Data JPA
- H2 Database (in-memory)
- Java 17

## Chạy ứng dụng

```bash
mvn spring-boot:run
```

Server chạy tại: `http://localhost:8080`

H2 Console: `http://localhost:8080/h2-console`
- JDBC URL: `jdbc:h2:mem:springdemo`
- Username: `sa`
- Password: *(để trống)*

## API Endpoints

### Authors

| Method | URL | Mô tả |
|--------|-----|-------|
| GET | `/api/authors` | Lấy tất cả tác giả |
| GET | `/api/authors/{id}` | Lấy tác giả theo ID |
| POST | `/api/authors` | Tạo tác giả mới |
| PUT | `/api/authors/{id}` | Cập nhật tác giả |
| DELETE | `/api/authors/{id}` | Xóa tác giả |

### Books

| Method | URL | Mô tả |
|--------|-----|-------|
| GET | `/api/books` | Lấy tất cả sách |
| GET | `/api/books/{id}` | Lấy sách theo ID |
| GET | `/api/books/author/{authorId}` | Lấy sách theo tác giả |
| POST | `/api/books` | Tạo sách mới |
| PUT | `/api/books/{id}` | Cập nhật sách |
| DELETE | `/api/books/{id}` | Xóa sách |

## Ví dụ request

**Tạo Author:**
```bash
curl -X POST http://localhost:8080/api/authors \
  -H "Content-Type: application/json" \
  -d '{"name": "Le Van C", "email": "levanc@example.com"}'
```

**Tạo Book:**
```bash
curl -X POST http://localhost:8080/api/books \
  -H "Content-Type: application/json" \
  -d '{"title": "Design Patterns", "isbn": "978-0201633610", "authorId": 1}'
```

**Lấy tất cả sách:**
```bash
curl http://localhost:8080/api/books
```

## Cấu trúc project

```
src/main/java/com/example/springdemo/
├── SpringDemoApplication.java
├── config/DataInitializer.java      # Dữ liệu mẫu
├── controller/
│   ├── AuthorController.java
│   └── BookController.java
├── dto/                             # Request/Response objects
├── exception/
├── model/
│   ├── Author.java                  # Entity 1
│   └── Book.java                    # Entity 2
├── repository/
│   ├── AuthorRepository.java
│   └── BookRepository.java
└── service/
    ├── AuthorService.java
    └── BookService.java
```
