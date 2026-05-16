package ru.productstar.api.repository;

import ru.productstar.api.entity.BookEntity;
import java.util.List;

public interface CustomBookRepository {
    List<BookEntity> findByCriteria(String inventoryNumberPattern, String titlePattern, String authorPattern);
}
