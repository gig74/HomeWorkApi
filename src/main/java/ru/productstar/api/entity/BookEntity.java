package ru.productstar.api.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Data;
import lombok.NoArgsConstructor;
import ru.productstar.api.model.Book;

import java.time.LocalDateTime;

@Entity
@Data
@NoArgsConstructor
public class BookEntity
{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String inventoryNumber;
    private String title;
    private String author;
    private String publisher;
    private String publicationYear;

    public BookEntity(Book book) {
        this.id = book.getId();
        this.inventoryNumber = book.getInventoryNumber();
        this.title = book.getTitle();
        this.author = book.getAuthor();
        this.publisher = book.getPublisher();
        this.publicationYear = book.getPublicationYear();
    }
}