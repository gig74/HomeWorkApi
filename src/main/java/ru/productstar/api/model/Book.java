package ru.productstar.api.model;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.NoArgsConstructor;
import ru.productstar.api.entity.BookEntity;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@Schema(description = "Entity для книги")
public class Book
{
    public Book(BookEntity bookEntity) {
        this.id = bookEntity.getId();
        this.inventoryNumber = bookEntity.getInventoryNumber();
        this.title = bookEntity.getTitle();
        this.author = bookEntity.getAuthor();
        this.publisher = bookEntity.getPublisher();
        this.publicationYear = bookEntity.getPublicationYear();
    }

    @Schema(description = "Уникальный идентификатор книги", example = "1")
    private Long id;

    @Schema(description = "Инвентарный номер", example = "26000001")
    private String inventoryNumber;

    @Schema(description = "Название книги", example = "Пример названия")
    private String title;

    @Schema(description = "Автор книги", example = "Пример автора")
    private String author;

    @Schema(description = "Издатель книги", example = "Пример издателя")
    private String publisher;

    @Schema(description = "Год издания книги", example = "2025")
    private String publicationYear;

}