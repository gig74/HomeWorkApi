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
    @PreAuthorize("hasAuthority('PERM_LIBRARIAN')")
    public ResponseEntity<User> createUser(@RequestBody User user) {
        User createdUser = userService.createUser(user);
        return new ResponseEntity<>(createdUser, HttpStatus.CREATED);
    }

    // Получение всех пользователей
    @GetMapping
    @PreAuthorize("hasAuthority('PERM_LIBRARIAN')")
    //@SecurityRequirement(name = "basicAuth") // Ссылаемся на имя из шага 1
    public List<User> getAllUsers() {
        return userService.getAllUsers();
    }

    // Получение пользователя по ID
    @GetMapping("/{id}")
    @PreAuthorize("hasAuthority('PERM_LIBRARIAN')")
    public ResponseEntity<User> getUserById(@PathVariable Long id) {
        User user = userService.getUserById(id);
        return ResponseEntity.ok(user);
    }

    // Обновление пользователя
    @PutMapping("/{id}")
    @PreAuthorize("hasAuthority('PERM_LIBRARIAN')")
    public ResponseEntity<User> updateUser(@PathVariable Long id, @RequestBody User user) {
        User updatedUser = userService.updateUser(id, user);
        return ResponseEntity.ok(updatedUser);
    }

    // Назначить/убрать пользователя из библиотекарей
    @PutMapping("/setadmin")
    @PreAuthorize("hasAuthority('PERM_LIBRARIAN')")
    public int setAdminUser(@RequestBody IsAdminDTO isAdminDTO) {
        int rowCount = userService.setAdminUser(isAdminDTO.getUsername(), isAdminDTO.getIsAdmin());
        return rowCount ;
    }

    // Назначить пароль пользователю
    @PutMapping("/password")
    @PreAuthorize("hasAuthority('PERM_LIBRARIAN')")
    public int setPassword(@RequestBody ToSetUserPasswordDTO toSetUserPasswordDTO) {
        int rowCount = userService.setPassword(toSetUserPasswordDTO.getUsername(), toSetUserPasswordDTO.getPassword());
        return rowCount ;
    }

    // Удаление пользователя
    @DeleteMapping("/{id}")
    @PreAuthorize("hasAuthority('PERM_LIBRARIAN')")
    public ResponseEntity<Void> deleteUser(@PathVariable Long id) {
        userService.deleteUser(id);
        return ResponseEntity.noContent().build();
    }

    // Получение пользователей админов(библиотекарей)
//    @GetMapping("/admin")
//    @PreAuthorize("hasAuthority('PERM_LIBRARIAN')")
//    public List<User> getAdminUsers() {
//        return userService.getAdminUsers();
//    }

    // Количество пользователей
    @GetMapping("/count")
    @PreAuthorize("hasAuthority('PERM_LIBRARIAN')")
    public long getUserCount() {
        return userService.getUserCount();
    }
}