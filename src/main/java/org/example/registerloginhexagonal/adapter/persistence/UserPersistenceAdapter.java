package org.example.registerloginhexagonal.adapter.persistence;

import org.example.registerloginhexagonal.adapter.persistence.entity.UserEntity;
import org.example.registerloginhexagonal.adapter.persistence.repository.JpaUserRepository;
import org.example.registerloginhexagonal.domain.model.User;
import org.example.registerloginhexagonal.domain.port.outcoming.UserRepository;

import java.util.Optional;

public class UserPersistenceAdapter implements UserRepository {
    private final JpaUserRepository jpaUserRepository;

    public UserPersistenceAdapter(JpaUserRepository jpaUserRepository) {
        this.jpaUserRepository = jpaUserRepository;
    }

    @Override
    public boolean existsByEmail(String email) {
        return jpaUserRepository.existsByEmail(email);
    }

    @Override
    public User save(User user) {
        UserEntity userEntity = UserMapper.toEntity(user);
        UserEntity savedUserEntity = jpaUserRepository.save(userEntity);
        User userModel = UserMapper.toUser(savedUserEntity);
        return userModel;
    }

    @Override
    public Optional<User> findByEmail(String email) {
        return jpaUserRepository.findByEmail(email)
                .map(UserMapper::toUser);
    }
}
