package ru.yandex.practicum.catsgram.model;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.time.Instant;

@Data
@EqualsAndHashCode(of = "email")
public class User {

    Long id;
    String username;
    @Email(message = "Некорректный формат имейла")
    @NotBlank(message = "Имейл должен быть указан")
    String email;
    String password;
    Instant registrationDate;

}