package be.cinescope.cinescope_backend.Services;

import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import be.cinescope.cinescope_backend.Model.BL.User;
import be.cinescope.cinescope_backend.Model.Repositories.UserRepository;

@Service
public class UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public UserService(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    // Verifie les doublons avant insertion pour retourner un 409 clair plutot qu'une erreur de contrainte SQL.
    public User register(String usernameUser, String emailUser, String rawPasswordUser) {
        if (userRepository.findByEmailUser(emailUser) != null) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Cet email est deja utilise.");
        }

        if (userRepository.findByUsernameUser(usernameUser) != null) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Ce nom d'utilisateur est deja utilise.");
        }

        User user = new User(usernameUser, emailUser, passwordEncoder.encode(rawPasswordUser));
        return userRepository.save(user);
    }

    public User getById(Integer idUser) {
        return userRepository.findById(idUser)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Utilisateur introuvable."));
    }

    // Autorise la mise a jour uniquement si le nom/email n'est pas deja pris par un autre utilisateur.
    public User updateProfile(User user, String newUsernameUser, String newEmailUser) {
        User existingByUsername = userRepository.findByUsernameUser(newUsernameUser);
        if (existingByUsername != null && !existingByUsername.getIdUser().equals(user.getIdUser())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Ce nom d'utilisateur est deja utilise.");
        }

        User existingByEmail = userRepository.findByEmailUser(newEmailUser);
        if (existingByEmail != null && !existingByEmail.getIdUser().equals(user.getIdUser())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Cet email est deja utilise.");
        }

        user.setUsernameUser(newUsernameUser);
        user.setEmailUser(newEmailUser);
        return userRepository.save(user);
    }

    public void changePassword(User user, String currentPasswordUser, String newPasswordUser) {
        if (!passwordEncoder.matches(currentPasswordUser, user.getPasswordUser())) {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Mot de passe actuel incorrect.");
        }

        // Empeche de definir le meme mot de passe que l'actuel.
        if (passwordEncoder.matches(newPasswordUser, user.getPasswordUser())) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
                    "Le nouveau mot de passe doit être différent de l'actuel.");
        }

        user.setPasswordUser(passwordEncoder.encode(newPasswordUser));
        userRepository.save(user);
    }

    // Hash le schema avant stockage — verifie via passwordEncoder.matches() au login.
    public void setPattern(User user, String rawPattern) {
        user.setPatternHashUser(passwordEncoder.encode(rawPattern));
        userRepository.save(user);
    }

    public void removePattern(User user) {
        user.setPatternHashUser(null);
        userRepository.save(user);
    }
}
