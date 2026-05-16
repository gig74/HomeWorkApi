package ru.productstar.api.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.Parameters;
import io.swagger.v3.oas.annotations.security.SecurityRequirements;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ru.productstar.api.model.Book;
import ru.productstar.api.service.BookService;

import java.util.List;

@RestController
@RequestMapping("/api/books")
public class BookController {

    private BookService bookService;

    public BookController(BookService bookService) {
        this.bookService = bookService;
    }

    // Создание книги
    @PostMapping
    //@PreAuthorize("hasAuthority('PERM_LIBRARIAN')")
    public ResponseEntity<Book> createBook(@RequestBody Book book) {
        Book createdBook = bookService.createBook(book);
        return new ResponseEntity<>(createdBook, HttpStatus.CREATED);
    }

    // Получение всех книг
    @GetMapping
    //@PreAuthorize("hasAuthority('PERM_READER')")
    public List<Book> getAllBooks() {
        return bookService.getAllBooks();
    }

    // Получение книги по ID
    @GetMapping("/{id}")
    //@PreAuthorize("hasAuthority('PERM_READER')")
    public ResponseEntity<Book> getBookById(@PathVariable Long id) {
        Book book = bookService.getBookById(id);
        return ResponseEntity.ok(book);
    }

    // Поиск книги по шаблонам
    @GetMapping("public")
    @SecurityRequirements // Для отключения значка замка в swagger на публичном методе
    @Operation(summary = "Поиск книг с фильтрацией")
    @Parameters({
            @Parameter(name = "inventoryNumberPattern", description = "Шаблон инв.номера книги", example = "20260"),
            @Parameter(name = "titlePattern", description = "Шаблон названия книги", example = "порос"),
            @Parameter(name = "authorPattern", description = "Шаблон автора книги", example = "ихал")
    })
    public List<Book> searchBooks(@RequestParam(required = false) String inventoryNumberPattern, @RequestParam(required = false) String titlePattern,
                                  @RequestParam(required = false) String authorPattern) {
        return bookService.searchBooks(inventoryNumberPattern, titlePattern, authorPattern);
    }

    // Обновление книги
    @PutMapping("/{id}")
    //@PreAuthorize("hasAuthority('PERM_LIBRARIAN')")
    public ResponseEntity<Book> updateBook(@PathVariable Long id, @RequestBody Book book) {
        Book updatedBook = bookService.updateBook(id, book);
        return ResponseEntity.ok(updatedBook);
    }

    // Удаление книги
    @DeleteMapping("/{id}")
    //@PreAuthorize("hasAuthority('PERM_LIBRARIAN')")
    public ResponseEntity<Void> deleteBook(@PathVariable Long id) {
        bookService.deleteBook(id);
        return ResponseEntity.noContent().build();
    }

    // Количество книг
    @GetMapping("/count")
    @SecurityRequirements // Для отключения значка замка в swagger на публичном методе
    public long getBookCount() {
        return bookService.getBookCount();
    }

}
