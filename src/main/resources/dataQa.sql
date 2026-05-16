-- Вставляем системного пользователя system/manager если он ещё не определён, иначе просто ничего не делаем
INSERT INTO user_entity (username, hash_password, name, surname, phone, is_admin) VALUES
('system','$2a$10$Id.yCA9Vhb0MamHFUcAdmu83/onJoGDoGPEeUXcOMJkIPVAeD3tpK','System', 'System', '111-111-111-111', true)
on conflict do nothing ;
