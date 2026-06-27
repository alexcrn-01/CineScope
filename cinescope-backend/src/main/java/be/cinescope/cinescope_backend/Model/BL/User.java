package be.cinescope.cinescope_backend.Model.BL;

import java.time.LocalDateTime;

import org.hibernate.annotations.ColumnDefault;
import org.hibernate.annotations.CreationTimestamp;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

// Entite principale representant un compte utilisateur.
// La table est nommee "users" car USER est un mot reserve en SQL/MariaDB.
@Entity
@Table(name = "users")
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_user")
    private Integer idUser;

    @Column(name = "username_user", nullable = false, unique = true, length = 50)
    private String usernameUser;

    @Column(name = "email_user", nullable = false, unique = true, length = 255)
    private String emailUser;

    // Toujours stocke sous forme de hash BCrypt, jamais en clair.
    @Column(name = "password_user", nullable = false, length = 255)
    private String passwordUser;

    @ColumnDefault("'USER'")
    @Column(name = "role_user", nullable = false, length = 20)
    private String roleUser = "USER";

    // false = compte bloque par un admin. Le JWT existant sera rejete par JwtFilter.
    @ColumnDefault("1")
    @Column(name = "enabled_user", nullable = false)
    private boolean enabledUser = true;

    @CreationTimestamp
    @Column(name = "created_at_user", nullable = false, updatable = false)
    private LocalDateTime createdAtUser;

    // Hash BCrypt du schema de deverrouillage MFA. Null si l'utilisateur n'en a pas defini.
    @Column(name = "pattern_hash_user", length = 255)
    private String patternHashUser;

    public User() {
    }

    public User(String usernameUser, String emailUser, String passwordUser) {
        this.usernameUser = usernameUser;
        this.emailUser = emailUser;
        this.passwordUser = passwordUser;
    }

    public Integer getIdUser() {
        return idUser;
    }

    public void setIdUser(Integer idUser) {
        this.idUser = idUser;
    }

    public String getUsernameUser() {
        return usernameUser;
    }

    public void setUsernameUser(String usernameUser) {
        this.usernameUser = usernameUser;
    }

    public String getEmailUser() {
        return emailUser;
    }

    public void setEmailUser(String emailUser) {
        this.emailUser = emailUser;
    }

    public String getPasswordUser() {
        return passwordUser;
    }

    public void setPasswordUser(String passwordUser) {
        this.passwordUser = passwordUser;
    }

    public String getRoleUser() {
        return roleUser;
    }

    public void setRoleUser(String roleUser) {
        this.roleUser = roleUser;
    }

    public boolean isEnabledUser() {
        return enabledUser;
    }

    public void setEnabledUser(boolean enabledUser) {
        this.enabledUser = enabledUser;
    }

    public LocalDateTime getCreatedAtUser() {
        return createdAtUser;
    }

    public void setCreatedAtUser(LocalDateTime createdAtUser) {
        this.createdAtUser = createdAtUser;
    }

    public String getPatternHashUser() {
        return patternHashUser;
    }

    public void setPatternHashUser(String patternHashUser) {
        this.patternHashUser = patternHashUser;
    }

    // Indique si un second facteur d'authentification est configure pour ce compte.
    public boolean hasPattern() {
        return patternHashUser != null;
    }
}
