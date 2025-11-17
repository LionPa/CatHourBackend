package io.lionpa.cathour.controllers;

import io.lionpa.cathour.dto.UserRegistrationDTO;
import io.lionpa.cathour.dto.UserSettingsDTO;
import io.lionpa.cathour.models.User;
import io.lionpa.cathour.services.UserService;
import io.lionpa.cathour.util.Response;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("api/user")
public class UserController {

    private final UserService service;

    @Autowired
    public UserController(UserService service){
        this.service = service;
    }

    @GetMapping("settings")
    public Response<UserSettingsDTO> getSettings(Authentication authentication){
        return service.getSettings(authentication);
    }

}
