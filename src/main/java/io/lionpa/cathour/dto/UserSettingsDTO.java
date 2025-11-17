package io.lionpa.cathour.dto;

import io.lionpa.cathour.models.User;

public record UserSettingsDTO(String name, String email, String phone) {

    public UserSettingsDTO(User user){
        this(user.name, user.email, user.phoneNumber);
    }

}
