package ru.productstar.api.repository;


import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.Query;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Repository;

@Repository
public class CustomUserRepositoryImpl implements CustomUserRepository {
    @PersistenceContext
    private EntityManager entityManager;
    @Autowired
    private PasswordEncoder passwordEncoder;
    @Override
    public int setPassword(Long id, String password) {
        // Сначала сбрасываем ожидающие изменения в БД
        entityManager.flush();

        String sql = "UPDATE user_entity SET hash_password = :hashPassword WHERE id = :id";
        Query query = entityManager.createNativeQuery(sql);
        query.setParameter("id", id);
        query.setParameter("hashPassword", passwordEncoder.encode(password));
        int updatedCount = query.executeUpdate();

        // Теперь очищаем
        entityManager.clear();

        return updatedCount;
    }
}
