package be.cinescope.cinescope_backend.Controllers.DTO;

import jakarta.validation.constraints.NotBlank;

public class PatternRequest {

    @NotBlank
    private String pattern;

    public String getPattern() { return pattern; }
    public void setPattern(String pattern) { this.pattern = pattern; }
}
