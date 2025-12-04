package org.example.registerloginhexagonal.adapter.persistence.repository;

import org.example.registerloginhexagonal.adapter.persistence.entity.UserEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface JpaUserRepository extends JpaRepository<UserEntity, Long> {
    UserEntity save(UserEntity userEntity);
    boolean existsByEmail(String email);
    Optional<UserEntity> findByEmail(String email);
}
