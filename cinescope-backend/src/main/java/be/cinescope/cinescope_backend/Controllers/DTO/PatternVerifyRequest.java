package be.cinescope.cinescope_backend.Controllers.DTO;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public class PatternVerifyRequest {

    @Email
    @NotBlank
    private String emailUser;

    @NotBlank
    private String pattern;

    public String getEmailUser() { return emailUser; }
    public void setEmailUser(String emailUser) { this.emailUser = emailUser; }

    public String getPattern() { return pattern; }
    public void setPattern(String pattern) { this.pattern = pattern; }
}
