package ru.productstar.api.repository;

public interface CustomUserRepository {
    int setPassword(Long id, String password);
}
