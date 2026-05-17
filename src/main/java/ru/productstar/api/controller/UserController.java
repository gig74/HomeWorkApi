package ru.productstar.api.controller;

//import jakarta.validation.Valid;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import ru.productstar.api.dto.IsAdminDTO;
import ru.productstar.api.dto.ToSetUserPasswordDTO;
import ru.productstar.api.model.User;
import ru.productstar.api.service.UserService;

import java.util.List;

@RestController
@RequestMapping("/api/users")
public class UserController {

    private UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    // Создание пользователя
    @PostMapping
    public ResponseEntity<User> createUser(@RequestBody User user) {
        User createdUser = userService.createUser(user);
        return new ResponseEntity<>(createdUser, HttpStatus.CREATED);
    }

    // Получение всех пользователей
    @GetMapping
    //@SecurityRequirement(name = "basicAuth") // Ссылаемся на имя из шага 1
    public List<User> getAllUsers() {
        return userService.getAllUsers();
    }

    // Получение пользователя по ID
    @GetMapping("/{id}")
    public ResponseEntity<User> getUserById(@PathVariable Long id) {
        User user = userService.getUserById(id);
        return ResponseEntity.ok(user);
    }

    // Обновление пользователя
    @PutMapping("/{id}")
    public ResponseEntity<User> updateUser(@PathVariable Long id, @RequestBody User user) {
        User updatedUser = userService.updateUser(id, user);
        return ResponseEntity.ok(updatedUser);
    }

    // Назначить/убрать пользователя из библиотекарей
    @PutMapping("/setadmin")
    public int setAdminUser(@RequestBody IsAdminDTO isAdminDTO) {
        int rowCount = userService.setAdminUser(isAdminDTO.getUsername(), isAdminDTO.getIsAdmin());
        return rowCount ;
    }

    // Назначить пароль пользователю
    @PutMapping("/password")
    public int setPassword(@RequestBody ToSetUserPasswordDTO toSetUserPasswordDTO) {
        int rowCount = userService.setPassword(toSetUserPasswordDTO.getUsername(), toSetUserPasswordDTO.getPassword());
        return rowCount ;
    }

    // Удаление пользователя
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteUser(@PathVariable Long id) {
        userService.deleteUser(id);
        return ResponseEntity.noContent().build();
    }

    // Количество пользователей
    @GetMapping("/count")
    public long getUserCount() {
        return userService.getUserCount();
    }
}