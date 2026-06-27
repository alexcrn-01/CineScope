package be.cinescope.cinescope_backend.Controllers;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.DisabledException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

import be.cinescope.cinescope_backend.Controllers.DTO.AuthResponse;
import be.cinescope.cinescope_backend.Controllers.DTO.LoginRequest;
import be.cinescope.cinescope_backend.Controllers.DTO.MfaPendingResponse;
import be.cinescope.cinescope_backend.Controllers.DTO.PatternVerifyRequest;
import be.cinescope.cinescope_backend.Controllers.DTO.RegisterRequest;
import be.cinescope.cinescope_backend.Model.BL.User;
import be.cinescope.cinescope_backend.Model.Repositories.UserRepository;
import be.cinescope.cinescope_backend.Services.UserService;
import be.cinescope.cinescope_backend.security.JwtService;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final UserRepository userRepository;
    private final UserService userService;
    private final JwtService jwtService;
    private final AuthenticationManager authenticationManager;
    private final PasswordEncoder passwordEncoder;

    public AuthController(UserRepository userRepository, UserService userService,
            JwtService jwtService, AuthenticationManager authenticationManager,
            PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.userService = userService;
        this.jwtService = jwtService;
        this.authenticationManager = authenticationManager;
        this.passwordEncoder = passwordEncoder;
    }

    @PostMapping("/register")
    public ResponseEntity<?> register(@Valid @RequestBody RegisterRequest request) {
        User user = userService.register(
                request.getUsernameUser(), request.getEmailUser(), request.getPasswordUser());
        String token = jwtService.generateToken(user);
        return ResponseEntity.status(HttpStatus.CREATED).body(new AuthResponse(token));
    }

    // Si l'utilisateur a un schema de deverrouillage, on retourne mfaPending=true sans JWT.
    // Le client doit ensuite appeler /verify-pattern pour obtenir le token.
    @PostMapping("/login")
    public ResponseEntity<?> login(@Valid @RequestBody LoginRequest request) {
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        request.getEmailUser(), request.getPasswordUser()));

        User user = userRepository.findByEmailUser(request.getEmailUser());

        if (user.hasPattern()) {
            return ResponseEntity.ok(new MfaPendingResponse());
        }

        return ResponseEntity.ok(new AuthResponse(jwtService.generateToken(user)));
    }

    @PostMapping("/verify-pattern")
    public ResponseEntity<?> verifyPattern(@Valid @RequestBody PatternVerifyRequest request) {
        User user = userRepository.findByEmailUser(request.getEmailUser());
        if (user == null || !user.hasPattern()) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND,
                    "Utilisateur ou schéma introuvable.");
        }

        // Le schema est stocke sous forme de hash BCrypt, on le compare via passwordEncoder.
        if (!passwordEncoder.matches(request.getPattern(), user.getPatternHashUser())) {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Schéma incorrect.");
        }

        return ResponseEntity.ok(new AuthResponse(jwtService.generateToken(user)));
    }

    // Handlers locaux : prioritaires sur GlobalExceptionHandler pour les exceptions Spring Security au login.

    @ExceptionHandler(DisabledException.class)
    public ResponseEntity<?> handleDisabledException(DisabledException ex) {
        return ResponseEntity.status(HttpStatus.FORBIDDEN)
                .body("Votre compte a été bloqué par un administrateur.");
    }

    @ExceptionHandler(AuthenticationException.class)
    public ResponseEntity<?> handleAuthenticationException(AuthenticationException ex) {
        return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                .body("Email ou mot de passe incorrect.");
    }
}
