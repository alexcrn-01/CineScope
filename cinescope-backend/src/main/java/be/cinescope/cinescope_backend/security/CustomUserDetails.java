package be.cinescope.cinescope_backend.security;

import java.util.Collection;
import java.util.List;

import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import be.cinescope.cinescope_backend.Model.BL.User;

// Adapte l'entite User au contrat UserDetails de Spring Security.
public class CustomUserDetails implements UserDetails {

    private final User user;

    public CustomUserDetails(User user) {
        this.user = user;
    }

    public User getUser() {
        return user;
    }

    // Prefixe "ROLE_" requis par Spring Security pour les verifications hasRole().
    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return List.of(new SimpleGrantedAuthority("ROLE_" + user.getRoleUser()));
    }

    @Override
    public String getPassword() {
        return user.getPasswordUser();
    }

    // Spring Security utilise getUsername() comme identifiant unique — ici c'est l'email.
    @Override
    public String getUsername() {
        return user.getEmailUser();
    }

    // Expiration et verrouillage non geres : le blocage passe uniquement par isEnabled().
    @Override
    public boolean isAccountNonExpired() {
        return true;
    }

    @Override
    public boolean isAccountNonLocked() {
        return true;
    }

    @Override
    public boolean isCredentialsNonExpired() {
        return true;
    }

    // Retourne false si le compte a ete bloque par un admin (enabled_user = 0).
    @Override
    public boolean isEnabled() {
        return user.isEnabledUser();
    }
}
