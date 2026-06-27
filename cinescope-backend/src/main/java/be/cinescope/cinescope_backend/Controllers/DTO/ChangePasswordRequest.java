package be.cinescope.cinescope_backend.Controllers.DTO;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class ChangePasswordRequest {

    @NotBlank
    private String currentPasswordUser;

    @NotBlank
    @Size(min = 8, max = 255)
    private String newPasswordUser;

    public String getCurrentPasswordUser() {
        return currentPasswordUser;
    }

    public void setCurrentPasswordUser(String currentPasswordUser) {
        this.currentPasswordUser = currentPasswordUser;
    }

    public String getNewPasswordUser() {
        return newPasswordUser;
    }

    public void setNewPasswordUser(String newPasswordUser) {
        this.newPasswordUser = newPasswordUser;
    }
}
