package be.cinescope.cinescope_backend.Controllers.DTO;

import java.time.LocalDate;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;

public class WatchedRequest {

    @NotNull
    private Integer idMovie;

    @PastOrPresent(message = "La date de visionnage ne peut pas être dans le futur.")
    private LocalDate watchedDateUserMovieWatched;

    public Integer getIdMovie() {
        return idMovie;
    }

    public void setIdMovie(Integer idMovie) {
        this.idMovie = idMovie;
    }

    public LocalDate getWatchedDateUserMovieWatched() {
        return watchedDateUserMovieWatched;
    }

    public void setWatchedDateUserMovieWatched(LocalDate watchedDateUserMovieWatched) {
        this.watchedDateUserMovieWatched = watchedDateUserMovieWatched;
    }
}
