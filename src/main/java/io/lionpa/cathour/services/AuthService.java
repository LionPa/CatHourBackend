package io.lionpa.cathour.services;

import io.lionpa.cathour.dto.JwtToken;
import io.lionpa.cathour.dto.RegistrationConfirmationDTO;
import io.lionpa.cathour.dto.UserLoginDTO;
import io.lionpa.cathour.dto.UserRegistrationDTO;
import io.lionpa.cathour.models.User;
import io.lionpa.cathour.repositories.UserRepository;
import io.lionpa.cathour.security.JwtService;
import io.lionpa.cathour.util.Response;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.security.SecureRandom;
import java.time.Instant;
import java.util.*;

import static io.lionpa.cathour.util.Response.*;

@Service
public class AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;
    private final UserService userService;
    private final AuthenticationManager authenticationManager;

    @Autowired
    public AuthService(UserRepository userRepository, PasswordEncoder passwordEncoder, JwtService jwtService, UserService userService, AuthenticationManager authenticationManager) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtService = jwtService;
        this.userService = userService;
        this.authenticationManager = authenticationManager;
    }

    private static final Map<String, UnconfirmedUser> unconfirmedUsers = new HashMap<>();

    private record UnconfirmedUser(String confirmationCode, User unsavedUserData, long expirationTime){}

    @Scheduled(initialDelay = 1000, fixedRate = 1000 * 30)
    public void runWithInitialDelay() {
        long seconds = Instant.now().getEpochSecond();

        unconfirmedUsers.values().removeIf(user -> user.expirationTime < seconds);
    }

    public Response<String> register(UserRegistrationDTO registration) {
        if (userRepository.existsByEmail(registration.email())) {
            return badRequest("Пользователь с такой почтой уже существует");
        }

        User user = new User();
        user.name = registration.name();
        user.email = registration.email();
        user.passwordHash = (passwordEncoder.encode(registration.password()));
        user.role = User.Role.USER;

        String key = generateUnconfirmedUserKey();
        String confirmationCode = generateUserConfirmationCode();
        long expirationTime = Instant.now().getEpochSecond() + 60 * 5;

        unconfirmedUsers.put(key, new UnconfirmedUser(confirmationCode, user, expirationTime));

        System.out.println(confirmationCode + " Confirmation code"); // TODO Email sending

        return ok(key);
    }

    private String generateUnconfirmedUserKey(){
        return UUID.randomUUID().toString() + UUID.randomUUID();
    }

    private String generateUserConfirmationCode(){
        SecureRandom random = new SecureRandom();
        StringBuilder builder = new StringBuilder();
        for (int i = 0; i < 6; i++){
            builder.append(random.nextInt(10));
        }
        return builder.toString();
    }

    public Response<JwtToken> confirmRegistration(RegistrationConfirmationDTO confirmation) {
        UnconfirmedUser unconfirmedUser = unconfirmedUsers.get(confirmation.key());

        if (unconfirmedUser == null) return gone();

        if (!(confirmation.code().equals(unconfirmedUser.confirmationCode))) return badRequest("Неверный код");

        User user = userRepository.save(unconfirmedUser.unsavedUserData);

        unconfirmedUsers.remove(confirmation.key());

        String token = jwtService.generateToken(user);
        return ok(new JwtToken(token));
    }

    public Response<JwtToken> login(UserLoginDTO login){
        Optional<User> optionalUser = userRepository.findByEmail(login.email());
        if (optionalUser.isEmpty()) return badRequest("Не верная почта или пароль");

        User user = optionalUser.get();

        if (passwordEncoder.encode(login.password()).equals(user.passwordHash)) return badRequest("Не верная почта или пароль");

        authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(
                login.email(),
                login.password()
        ));

        String token = jwtService.generateToken(user);
        return ok(new JwtToken(token));
    }
}
