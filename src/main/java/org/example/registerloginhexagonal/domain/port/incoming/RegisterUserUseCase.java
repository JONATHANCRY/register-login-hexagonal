package org.example.registerloginhexagonal.domain.port.incoming;

import org.example.registerloginhexagonal.application.command.RegisterUserCommand;
import org.example.registerloginhexagonal.domain.model.User;

public interface RegisterUserUseCase {
    User register(RegisterUserCommand command);
}
