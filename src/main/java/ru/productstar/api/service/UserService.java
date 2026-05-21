package ru.productstar.api.service;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.productstar.api.entity.UserEntity;
import ru.productstar.api.model.User;
import ru.productstar.api.repository.UserRepository;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class UserService {

    private UserRepository userRepository;
    private PasswordEncoder passwordEncoder;

    public UserService(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Transactional
    public User createUser(User user) {
        if (userRepository.findByUsername(user.getUsername()).isPresent()) {
            throw new RuntimeException("Username already exists");
        }
        user.setId(null);
        user.setHashPassword(passwordEncoder.encode(user.getHashPassword()));
        UserEntity userEntity = userRepository.save(new UserEntity(user));

        return new User(userEntity);
    }

    public List<User> getAllUsers() {
        return userRepository.findAll().stream()
                .map(this::clearHashPassword).map(User::new).collect(Collectors.toList());
    }

    public User getUserById(Long id) {
        Optional<UserEntity> userEntityOptional = userRepository.findById(id);
        if (!userEntityOptional.isPresent())
            new RuntimeException("User not found");
        UserEntity userEntity = userEntityOptional.get();
        userEntity = clearHashPassword(userEntity);
        return new User(userEntity);
    }

    @Transactional
    public User updateUser(Long id, User userDetails) {
        UserEntity userEntity = new UserEntity(getUserByIdWithHashPwd(id));
        userEntity.setUsername(userDetails.getUsername());
        userEntity.setName(userDetails.getName());
        userEntity.setSurname(userDetails.getSurname());
        userEntity.setPhone(userDetails.getPhone());
        userEntity.setIsAdmin(userDetails.getIsAdmin());
        userRepository.save(userEntity);
        userEntity = clearHashPassword(userEntity);
        return new User(userEntity);
    }

    @Transactional
    public int setAdminUser(String username, Boolean isAdmin) {
        Optional<UserEntity> userEntityOptional = userRepository.findByUsername(username);
        if (!userEntityOptional.isPresent()) {
            throw new RuntimeException("Username not exists");
        }
        int rowCount = userRepository.setAdmin(userEntityOptional.get().getId(), isAdmin);
        return rowCount;
    }

    @Transactional
    public int setPassword(String username, String password) {
        Optional<UserEntity> userEntityOptional = userRepository.findByUsername(username);
        if (!userEntityOptional.isPresent()) {
            throw new RuntimeException("Username not exists");
        }
        int rowCount = userRepository.setPassword(userEntityOptional.get().getId(), password);
        return rowCount;
    }

    @Transactional
    public void deleteUser(Long id) {
        userRepository.deleteById(id);
    }

    public User getUserByUsername(String username) {
        UserEntity userEntity = userRepository.findByUsername(username).get();
        return new User(userEntity);
    }

    public long getUserCount() {
        return userRepository.count();
    }


    private User getUserByIdWithHashPwd(Long id) {
        Optional<UserEntity> userEntityOptional = userRepository.findById(id);
        if (!userEntityOptional.isPresent())
            new RuntimeException("User not found");
        return new User(userEntityOptional.get());
    }

    private UserEntity clearHashPassword(UserEntity userEntity) {
        userEntity.setHashPassword(null);
        return userEntity;
    }
}