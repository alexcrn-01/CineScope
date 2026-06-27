package be.cinescope.cinescope_backend.Controllers.DTO;

import java.time.LocalDateTime;
import java.util.List;

import be.cinescope.cinescope_backend.Model.BL.User;

public class UserProfileResponse {

    private Integer idUser;
    private String usernameUser;
    private String emailUser;
    private String roleUser;
    private LocalDateTime createdAtUser;
    private List<FavoriteResponse> favoriteMovies;

    public UserProfileResponse() {
    }

    public static UserProfileResponse from(User user, List<FavoriteResponse> favoriteMovies) {
        UserProfileResponse response = new UserProfileResponse();
        response.idUser = user.getIdUser();
        response.usernameUser = user.getUsernameUser();
        response.emailUser = user.getEmailUser();
        response.roleUser = user.getRoleUser();
        response.createdAtUser = user.getCreatedAtUser();
        response.favoriteMovies = favoriteMovies;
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

    public LocalDateTime getCreatedAtUser() {
        return createdAtUser;
    }

    public void setCreatedAtUser(LocalDateTime createdAtUser) {
        this.createdAtUser = createdAtUser;
    }

    public List<FavoriteResponse> getFavoriteMovies() {
        return favoriteMovies;
    }

    public void setFavoriteMovies(List<FavoriteResponse> favoriteMovies) {
        this.favoriteMovies = favoriteMovies;
    }
}
