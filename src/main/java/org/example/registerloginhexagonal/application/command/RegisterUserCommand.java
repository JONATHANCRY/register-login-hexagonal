package org.example.registerloginhexagonal.application.command;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class RegisterUserCommand {
    private String email;
    private String password;
    private String firstname;
    private String lastname;
    private int age;
}

