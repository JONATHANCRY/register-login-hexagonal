package org.example.registerloginhexagonal.domain.port.outcoming;

import org.example.registerloginhexagonal.domain.model.User;

import java.util.Optional;

public interface UserRepository {
    boolean existsByEmail(String email);
    User save(User user);
    Optional<User> findByEmail(String email);
}
