-- Создаем таблицу users если не создана для постоянного использования

CREATE TABLE IF NOT EXISTS user_entity (
    id bigint GENERATED ALWAYS AS IDENTITY,
    username VARCHAR(50) NOT NULL UNIQUE,
    hash_password VARCHAR(512) NOT NULL,
    name VARCHAR(50) NOT NULL,
    surname VARCHAR(100) NOT NULL,
    phone VARCHAR(20) NOT NULL,
    is_admin BOOLEAN NOT NULL DEFAULT false,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    UNIQUE (name, surname, phone) -- чтоб дважды одного и того же не завести
);


-- Создаем таблицу книг в библиотеке если не создана для постоянного использования

CREATE TABLE IF NOT EXISTS book_entity (
    id bigint GENERATED ALWAYS AS IDENTITY,
    inventory_number VARCHAR(100) NOT NULL UNIQUE,
    title VARCHAR(300) NOT NULL,
    author VARCHAR(200) NOT NULL,
    publisher VARCHAR(100) NOT NULL,
    publication_year VARCHAR(4) NOT NULL ,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);
