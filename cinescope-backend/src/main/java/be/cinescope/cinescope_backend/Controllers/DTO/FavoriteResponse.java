package be.cinescope.cinescope_backend.Controllers.DTO;

import java.time.LocalDate;

import be.cinescope.cinescope_backend.Model.BL.Movie;
import be.cinescope.cinescope_backend.Model.IntermediateTable.UserFavorite;

public class FavoriteResponse {

    private Integer idMovie;
    private String titleMovie;
    private String posterPathMovie;
    private LocalDate releaseDateMovie;
    private Float averageRatingMovie;
    private Integer positionUserFavorite;

    public static FavoriteResponse from(UserFavorite entry) {
        Movie movie = entry.getMovie();
        FavoriteResponse response = new FavoriteResponse();
        response.idMovie = movie.getIdMovie();
        response.titleMovie = movie.getTitleMovie();
        response.posterPathMovie = movie.getPosterPathMovie();
        response.releaseDateMovie = movie.getReleaseDateMovie();
        response.averageRatingMovie = movie.getAverageRatingMovie();
        response.positionUserFavorite = entry.getPositionUserFavorite();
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

    public Integer getPositionUserFavorite() {
        return positionUserFavorite;
    }
}
