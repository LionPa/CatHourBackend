package io.lionpa.cathour.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record UserLoginDTO(
        @NotBlank(message = "Email не должен быть пустым")
        @Email(message = "Не корректный Email")
        String email,

        @NotBlank(message = "Пароль не должен быть пустым")
        @Size(min = 6, max = 32, message = "Длина пароля должна быть от 6 до 32 символов")
        String password
) { }
