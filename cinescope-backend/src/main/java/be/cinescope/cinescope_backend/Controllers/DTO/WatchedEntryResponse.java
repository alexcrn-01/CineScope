package be.cinescope.cinescope_backend.Controllers.DTO;

import java.time.LocalDate;

import be.cinescope.cinescope_backend.Model.BL.Movie;
import be.cinescope.cinescope_backend.Model.IntermediateTable.UserMovieWatched;

public class WatchedEntryResponse {

    private Integer idMovie;
    private String titleMovie;
    private String posterPathMovie;
    private LocalDate releaseDateMovie;
    private Float averageRatingMovie;
    private LocalDate watchedDateUserMovieWatched;
    private Float ratingUserMovieWatched;

    public static WatchedEntryResponse from(UserMovieWatched entry) {
        Movie movie = entry.getMovie();
        WatchedEntryResponse response = new WatchedEntryResponse();
        response.idMovie = movie.getIdMovie();
        response.titleMovie = movie.getTitleMovie();
        response.posterPathMovie = movie.getPosterPathMovie();
        response.releaseDateMovie = movie.getReleaseDateMovie();
        response.averageRatingMovie = movie.getAverageRatingMovie();
        response.watchedDateUserMovieWatched = entry.getWatchedDateUserMovieWatched();
        response.ratingUserMovieWatched = entry.getRatingUserMovieWatched();
        return response;
    }

    public Integer getIdMovie() {
        return idMovie;
    }

    public String getTitleMovie() {
        return titleMovie;
    }

    public String getPosterPathMovie() {
        return posterPathMovie;
    }

    public LocalDate getReleaseDateMovie() {
        return releaseDateMovie;
    }

    public Float getAverageRatingMovie() {
        return averageRatingMovie;
    }

    public LocalDate getWatchedDateUserMovieWatched() {
        return watchedDateUserMovieWatched;
    }

    public Float getRatingUserMovieWatched() {
        return ratingUserMovieWatched;
    }
}
