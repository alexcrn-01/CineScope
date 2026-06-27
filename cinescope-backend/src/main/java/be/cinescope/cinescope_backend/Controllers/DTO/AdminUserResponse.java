package be.cinescope.cinescope_backend.Controllers.DTO;

import java.time.LocalDateTime;

import be.cinescope.cinescope_backend.Model.BL.User;

public class AdminUserResponse {

    private Integer idUser;
    private String usernameUser;
    private String emailUser;
    private String roleUser;
    private boolean enabledUser;
    private LocalDateTime createdAtUser;

    public static AdminUserResponse from(User user) {
        AdminUserResponse response = new AdminUserResponse();
        response.idUser = user.getIdUser();
        response.usernameUser = user.getUsernameUser();
        response.emailUser = user.getEmailUser();
        response.roleUser = user.getRoleUser();
        response.enabledUser = user.isEnabledUser();
        response.createdAtUser = user.getCreatedAtUser();
        return response;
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
}
