package ru.productstar.api.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import ru.productstar.api.entity.BookEntity;
import java.util.Optional;

@Repository
public interface BookRepository extends JpaRepository<BookEntity, Long>, CustomBookRepository {
    Optional<BookEntity> findByInventoryNumber(String inventoryNumber);
}
