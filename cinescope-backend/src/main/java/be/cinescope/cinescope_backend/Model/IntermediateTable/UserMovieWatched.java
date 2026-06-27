package be.cinescope.cinescope_backend.Model.IntermediateTable;

import java.time.LocalDate;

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
@Table(name = "user_movie_watched")
public class UserMovieWatched {

    @EmbeddedId
    private UserMovieWatchedKey id;

    @ManyToOne
    @MapsId("idUser")
    @JoinColumn(name = "id_user")
    private User user;

    @ManyToOne
    @MapsId("idMovie")
    @JoinColumn(name = "id_movie")
    private Movie movie;

    @Column(name = "rating_user_movie_watched")
    @jakarta.validation.constraints.DecimalMin(value = "0.0", inclusive = true)
    @jakarta.validation.constraints.DecimalMax(value = "5.0", inclusive = true)
    private Float ratingUserMovieWatched;

    @Column(name = "review_user_movie_watched", columnDefinition = "TEXT")
    private String reviewUserMovieWatched;

    @Column(name = "watched_date_user_movie_watched")
    private LocalDate watchedDateUserMovieWatched;

    public UserMovieWatched() {
    }

    public UserMovieWatched(User user, Movie movie) {
        this.id = new UserMovieWatchedKey(user.getIdUser(), movie.getIdMovie());
        this.user = user;
        this.movie = movie;
    }

    public UserMovieWatchedKey getId() {
        return id;
    }

    public void setId(UserMovieWatchedKey id) {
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

    public Float getRatingUserMovieWatched() {
        return ratingUserMovieWatched;
    }

    public void setRatingUserMovieWatched(Float ratingUserMovieWatched) {
        this.ratingUserMovieWatched = ratingUserMovieWatched;
    }

    public String getReviewUserMovieWatched() {
        return reviewUserMovieWatched;
    }

    public void setReviewUserMovieWatched(String reviewUserMovieWatched) {
        this.reviewUserMovieWatched = reviewUserMovieWatched;
    }

    public LocalDate getWatchedDateUserMovieWatched() {
        return watchedDateUserMovieWatched;
    }

    public void setWatchedDateUserMovieWatched(LocalDate watchedDateUserMovieWatched) {
        this.watchedDateUserMovieWatched = watchedDateUserMovieWatched;
    }
}
