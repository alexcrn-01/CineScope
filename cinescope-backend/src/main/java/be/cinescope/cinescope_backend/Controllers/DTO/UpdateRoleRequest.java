package be.cinescope.cinescope_backend.Controllers.DTO;

import jakarta.validation.constraints.Pattern;

public class UpdateRoleRequest {

    @Pattern(regexp = "USER|ADMIN", message = "Le role doit etre USER ou ADMIN.")
    private String roleUser;

    public String getRoleUser() {
        return roleUser;
    }

    public void setRoleUser(String roleUser) {
        this.roleUser = roleUser;
    }
}
