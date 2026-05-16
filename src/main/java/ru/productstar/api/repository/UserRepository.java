package ru.productstar.api.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import ru.productstar.api.entity.UserEntity;

import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<UserEntity, Long>,CustomUserRepository  {
    Optional<UserEntity> findByUsername(String username);

    @Modifying (flushAutomatically = true, clearAutomatically = true)
    @Query (value = "UPDATE user_entity SET is_admin = :isAdmin WHERE id = :id",
            nativeQuery = true) // если без nativeQuery, то надо писать на JPQL, а native - передаст в БД "как есть"
    int setAdmin(@Param("id") Long id,@Param("isAdmin") Boolean isAdmin);

}
