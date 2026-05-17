CREATE SCHEMA IF NOT EXISTS book_user AUTHORIZATION book_user;
ALTER ROLE book_user SET search_path TO book_user, public;