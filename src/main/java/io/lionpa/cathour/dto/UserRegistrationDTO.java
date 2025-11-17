package io.lionpa.cathour.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record UserRegistrationDTO(
        @NotBlank(message = "Имя не должно быть пустым")
        @Schema(description = "Имя пользователя для регистрации")
        String name,

        @NotBlank(message = "Email не должен быть пустым")
        @Email(message = "Не корректный Email")
        @Schema(description = "Email пользователя для регистрации")
        String email,

        @NotBlank(message = "Пароль не должен быть пустым")
        @Size(min = 6, max = 32, message = "Длина пароля должна быть от 6 до 32 символов")
        @Schema(description = "Пароль пользователя для регистрации")
        String password
) { }
