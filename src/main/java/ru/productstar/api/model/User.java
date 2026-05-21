package ru.productstar.api.model;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.NoArgsConstructor;
import ru.productstar.api.entity.UserEntity;

@Data
@NoArgsConstructor
@Schema(description = "Пользователи")
public class User {
    @Schema(description = "Уникальный идентификатор пользователя", example = "1")
    private Long id;
    @Schema(description = "Ник пользователя", example = "ivan")
    private String username;
    @Schema(description = "Пароль(не отображается при запросах)", example = "XhZmq0_K9")
    private String hashPassword;
    @Schema(description = "Имя пользователя", example = "Иван")
    private String name;
    @Schema(description = "Фамилия пользователя", example = "Иванов")
    private String surname;
    @Schema(description = "Телефон пользователя", example = "555-55-55")
    private String phone;
    @Schema(description = "Признак библиотекаря", example = "false")
    private Boolean isAdmin;

    public User(UserEntity userEntity) {
        this.id = userEntity.getId();
        this.username = userEntity.getUsername();
        this.hashPassword = userEntity.getHashPassword();
        this.name = userEntity.getName();
        this.surname = userEntity.getSurname();
        this.phone = userEntity.getPhone();
        this.isAdmin = userEntity.getIsAdmin();
    }
}
