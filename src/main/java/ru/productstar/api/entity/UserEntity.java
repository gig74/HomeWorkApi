package ru.productstar.api.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Data;
import lombok.NoArgsConstructor;
import ru.productstar.api.model.User;

import java.time.LocalDateTime;

@Entity
@Data
@NoArgsConstructor
public class UserEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String username;
    private String hashPassword;
    private String name;
    private String surname;
    private String phone;
    private Boolean isAdmin;

    public UserEntity (User user) {
        this.id = user.getId();
        this.username = user.getUsername();
        this.hashPassword = user.getHashPassword();
        this.name = user.getName();
        this.surname = user.getSurname();
        this.phone = user.getPhone();
        this.isAdmin = user.getIsAdmin();
    }
}
