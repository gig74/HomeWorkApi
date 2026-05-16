package ru.productstar.api.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.productstar.api.entity.BookEntity;
import ru.productstar.api.model.Book;
import ru.productstar.api.repository.BookRepository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class BookService {

    private BookRepository bookRepository;

    public BookService(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }

    @Transactional
    public Book createBook(Book book) {
        if (bookRepository.findByInventoryNumber(book.getInventoryNumber()).isPresent()) {
            throw new RuntimeException("Inventory number already exists");
        }
        book.setId(null);
        BookEntity bookEntity = bookRepository.save(new BookEntity(book));
        return new Book(bookEntity);
    }

    public List<Book> getAllBooks() {
        return bookRepository.findAll().stream().map(Book::new).collect(Collectors.toList());
    }

    public Book getBookById(Long id) {
        Optional<BookEntity> bookEntityOptional = bookRepository.findById(id);
        if (!bookEntityOptional.isPresent())
            new RuntimeException("Book not found");
        return new Book(bookEntityOptional.get());
    }

    // Поиск по нескольким критериям
    public List<Book> searchBooks(String inventoryNumberPattern, String titlePattern, String authorPattern) {
        return bookRepository.findByCriteria(inventoryNumberPattern, titlePattern, authorPattern)
                .stream().map(Book::new).collect(Collectors.toList());
    }

    @Transactional
    public Book updateBook(Long id, Book bookDetails) {
        BookEntity bookEntity = new BookEntity(getBookById(id));
        bookEntity.setInventoryNumber(bookDetails.getInventoryNumber());
        bookEntity.setTitle(bookDetails.getTitle());
        bookEntity.setAuthor(bookDetails.getAuthor());
        bookEntity.setPublisher(bookDetails.getPublisher());
        bookEntity.setPublicationYear(bookDetails.getPublicationYear());
        bookRepository.save(bookEntity);
        return new Book(bookEntity);
    }

    @Transactional
    public void deleteBook(Long id) {
        bookRepository.deleteById(id);
    }

    public long getBookCount() {
        return bookRepository.count();
    }

}
