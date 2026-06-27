package be.cinescope.cinescope_backend.Model.IntermediateTable;

import be.cinescope.cinescope_backend.Model.BL.Movie;
import be.cinescope.cinescope_backend.Model.BL.User;
import jakarta.persistence.Column;
import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.MapsId;
import jakarta.persistence.Table;

@Entity
@Table(name = "user_favorite")
public class UserFavorite {

    @EmbeddedId
    private UserFavoriteKey id;

    @ManyToOne
    @MapsId("idUser")
    @JoinColumn(name = "id_user")
    private User user;

    @ManyToOne
    @MapsId("idMovie")
    @JoinColumn(name = "id_movie")
    private Movie movie;

    @Column(name = "position_user_favorite")
    private Integer positionUserFavorite;

    public UserFavorite() {
    }

    public UserFavorite(User user, Movie movie, Integer positionUserFavorite) {
        this.id = new UserFavoriteKey(user.getIdUser(), movie.getIdMovie());
        this.user = user;
        this.movie = movie;
        this.positionUserFavorite = positionUserFavorite;
    }

    public UserFavoriteKey getId() {
        return id;
    }

    public void setId(UserFavoriteKey id) {
        this.id = id;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public Movie getMovie() {
        return movie;
    }

    public void setMovie(Movie movie) {
        this.movie = movie;
    }

    public Integer getPositionUserFavorite() {
        return positionUserFavorite;
    }

    public void setPositionUserFavorite(Integer positionUserFavorite) {
        this.positionUserFavorite = positionUserFavorite;
    }
}
