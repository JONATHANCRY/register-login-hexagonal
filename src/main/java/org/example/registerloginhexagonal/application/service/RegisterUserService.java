package org.example.registerloginhexagonal.application.service;

import org.example.registerloginhexagonal.application.command.RegisterUserCommand;
import org.example.registerloginhexagonal.domain.model.User;
import org.example.registerloginhexagonal.domain.port.incoming.RegisterUserUseCase;
import org.example.registerloginhexagonal.domain.port.outcoming.UserRepository;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

public class RegisterUserService implements RegisterUserUseCase {
    private final UserRepository userRepository;

    public RegisterUserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public User register(RegisterUserCommand command) {
        if (userRepository.existsByEmail(command.getEmail())){
            throw new IllegalStateException("Email already exists");
        }
        String passwordHash = hashPassword(command.getPassword());
        User user = new User(
                command.getEmail(),
                passwordHash,
                command.getFirstname(),
                command.getLastname(),
                command.getAge(),
                false,
                null
        );

        return userRepository.save(user);
    }

    private String hashPassword(String rawPassword) {
        try {
            MessageDigest digest = MessageDigest.getInstance("SHA-256");
            byte[] bytes = digest.digest(rawPassword.getBytes(StandardCharsets.UTF_8));
            StringBuilder sb = new StringBuilder();
            for (byte b : bytes) {
                sb.append(String.format("%02x", b));
            }
            return sb.toString();
        } catch (NoSuchAlgorithmException e) {
            throw new RuntimeException("Hash error", e);
        }
    }
}
