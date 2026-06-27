package be.cinescope.cinescope_backend.security;

import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import be.cinescope.cinescope_backend.Model.BL.User;
import be.cinescope.cinescope_backend.Model.Repositories.UserRepository;

@Service
public class CustomUserDetailsService implements UserDetailsService {

    private final UserRepository userRepository;

    public CustomUserDetailsService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    // Utilise par Spring Security lors de l'authentification par email/mot de passe (login).
    @Override
    public UserDetails loadUserByUsername(String emailUser) throws UsernameNotFoundException {
        User user = userRepository.findByEmailUser(emailUser);

        if (user == null) {
            throw new UsernameNotFoundException("Aucun utilisateur trouve avec l'email : " + emailUser);
        }

        return new CustomUserDetails(user);
    }

    // Utilise par JwtFilter pour recharger l'utilisateur a partir de l'ID stocke dans le token.
    public UserDetails loadUserById(Integer idUser) throws UsernameNotFoundException {
        return userRepository.findById(idUser)
                .map(CustomUserDetails::new)
                .orElseThrow(() -> new UsernameNotFoundException("Aucun utilisateur trouve avec l'id : " + idUser));
    }
}
