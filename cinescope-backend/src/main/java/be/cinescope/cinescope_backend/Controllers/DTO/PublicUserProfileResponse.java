package be.cinescope.cinescope_backend.Controllers.DTO;

import java.time.LocalDateTime;
import java.util.List;

import be.cinescope.cinescope_backend.Model.BL.User;

public class PublicUserProfileResponse {

    private Integer idUser;
    private String usernameUser;
    private LocalDateTime createdAtUser;
    private List<FavoriteResponse> favoriteMovies;

    public PublicUserProfileResponse() {
    }

    public static PublicUserProfileResponse from(User user, List<FavoriteResponse> favoriteMovies) {
        PublicUserProfileResponse response = new PublicUserProfileResponse();
        response.idUser = user.getIdUser();
        response.usernameUser = user.getUsernameUser();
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
