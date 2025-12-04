package org.example.registerloginhexagonal.adapter.persistence;

import org.example.registerloginhexagonal.adapter.persistence.entity.UserEntity;
import org.example.registerloginhexagonal.domain.model.User;

public class UserMapper {

    public static UserEntity toEntity(User user){
        UserEntity userEntity = new UserEntity();
        userEntity.setEmail(user.getEmail());
        userEntity.setPassword(user.getPassword());
        userEntity.setFirstname(user.getFirstname());
        userEntity.setLastname(user.getLastname());
        userEntity.setAge(user.getAge());
        userEntity.setVerified(user.isVerified());
        userEntity.setVerificationToken(user.getVerificationToken());
        return userEntity;
    }

    public static User toUser(UserEntity userEntity){
        return new User(
//                userEntity.getId(),
                userEntity.getEmail(),
                userEntity.getPassword(),
                userEntity.getLastname(),
                userEntity.getFirstname(),
                userEntity.getAge(),
                userEntity.isVerified(),
                userEntity.getVerificationToken()
        );
    }
}
