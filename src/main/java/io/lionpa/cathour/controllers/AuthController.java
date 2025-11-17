package io.lionpa.cathour.controllers;

import io.lionpa.cathour.dto.RegistrationConfirmationDTO;
import io.lionpa.cathour.dto.UserLoginDTO;
import io.lionpa.cathour.dto.UserRegistrationDTO;
import io.lionpa.cathour.services.AuthService;
import io.lionpa.cathour.util.Response;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final AuthService authService;

    @Autowired
    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @Operation(
            description = "Регистрация пользователя. Отправляет код для подтверждения регистрации на почту",
            responses = {
                    @ApiResponse(
                            responseCode = "200",
                            description = "OK",
                            content = @Content
                    )
            }
    )
    @PostMapping("/register")
    public Response<String> register(@Valid @RequestBody UserRegistrationDTO registration) {
        return authService.register(registration);
    }

    @PostMapping("/confirmRegister")
    public Response<?> confirmRegister(@Valid @RequestBody RegistrationConfirmationDTO registrationConfirmation) {
        return authService.confirmRegistration(registrationConfirmation);
    }

    @PostMapping("/login")
    public Response<?> login(@Valid @RequestBody UserLoginDTO userLogin) {
        return authService.login(userLogin);
    }
}
