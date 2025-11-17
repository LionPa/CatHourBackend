package io.lionpa.cathour.services;

import io.lionpa.cathour.dto.UserSettingsDTO;
import io.lionpa.cathour.models.User;
import io.lionpa.cathour.repositories.UserRepository;
import io.lionpa.cathour.util.Response;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import static io.lionpa.cathour.util.Debug.log;
import static io.lionpa.cathour.util.Response.unauthorized;

@Service
public class UserService implements UserDetailsService {

    private final UserRepository repository;

    @Autowired
    public UserService(UserRepository repository){
        this.repository = repository;
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        log("Loading user: " + username);
        return repository.findByEmail(username)
                .orElseThrow(() -> new UsernameNotFoundException("Пользователя с такой почтой " + username + " нет!"));
    }

    public Response<UserSettingsDTO> getSettings(Authentication authentication) {
        if (authentication == null) return unauthorized();

        User user = ((User) authentication.getPrincipal());
        return Response.ok(new UserSettingsDTO(user));

    }
}

