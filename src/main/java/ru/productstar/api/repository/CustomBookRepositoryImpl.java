package ru.productstar.api.repository;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.Query;
import org.springframework.stereotype.Repository;
import ru.productstar.api.entity.BookEntity;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Repository
public class CustomBookRepositoryImpl implements CustomBookRepository{

    @PersistenceContext
    private EntityManager entityManager;

    @Override
    public List<BookEntity> findByCriteria(String inventoryNumberPattern, String titlePattern, String authorPattern) {
        StringBuilder sql = new StringBuilder("SELECT * FROM book_entity WHERE 1=1");
        Map<String, Object> params = new HashMap<>();

        if (inventoryNumberPattern != null && !inventoryNumberPattern.isEmpty()) {
            sql.append(" AND inventory_number LIKE :inventoryNumberPattern");
            params.put("inventoryNumberPattern", "%" + inventoryNumberPattern + "%");
        }

        if (titlePattern != null && !titlePattern.isEmpty()) {
            sql.append(" AND title LIKE :titlePattern");
            params.put("titlePattern", "%" + titlePattern + "%");
        }

        if (authorPattern != null && !authorPattern.isEmpty()) {
            sql.append(" AND author LIKE :authorPattern");
            params.put("authorPattern", "%" + authorPattern + "%");
        }

        sql.append(" ORDER BY id");

        Query query = entityManager.createNativeQuery(sql.toString(), BookEntity.class);

        for (Map.Entry<String, Object> entry : params.entrySet()) {
            query.setParameter(entry.getKey(), entry.getValue());
        }

        return query.getResultList();
    }
}
