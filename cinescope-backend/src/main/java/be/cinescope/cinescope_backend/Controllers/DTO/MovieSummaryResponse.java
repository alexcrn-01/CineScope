package be.cinescope.cinescope_backend.Controllers.DTO;

import java.time.LocalDate;

import be.cinescope.cinescope_backend.Model.BL.Movie;

public class MovieSummaryResponse {

    private Integer idMovie;
    private String titleMovie;
    private String posterPathMovie;
    private LocalDate releaseDateMovie;
    private Float averageRatingMovie;
    private Integer voteCountMovie;

    public static MovieSummaryResponse from(Movie movie) {
        MovieSummaryResponse response = new MovieSummaryResponse();
        response.idMovie = movie.getIdMovie();
        response.titleMovie = movie.getTitleMovie();
        response.posterPathMovie = movie.getPosterPathMovie();
        response.releaseDateMovie = movie.getReleaseDateMovie();
        response.averageRatingMovie = movie.getAverageRatingMovie();
        response.voteCountMovie = movie.getVoteCountMovie();
        return response;
    }

    public Integer getIdMovie() {
        return idMovie;
    }

    public void setIdMovie(Integer idMovie) {
        this.idMovie = idMovie;
    }

    public String getTitleMovie() {
        return titleMovie;
    }

    public void setTitleMovie(String titleMovie) {
        this.titleMovie = titleMovie;
    }

    public String getPosterPathMovie() {
        return posterPathMovie;
    }

    public void setPosterPathMovie(String posterPathMovie) {
        this.posterPathMovie = posterPathMovie;
    }

    public LocalDate getReleaseDateMovie() {
        return releaseDateMovie;
    }

    public void setReleaseDateMovie(LocalDate releaseDateMovie) {
        this.releaseDateMovie = releaseDateMovie;
    }

    public Float getAverageRatingMovie() {
        return averageRatingMovie;
    }

    public void setAverageRatingMovie(Float averageRatingMovie) {
        this.averageRatingMovie = averageRatingMovie;
    }

    public Integer getVoteCountMovie() {
        return voteCountMovie;
    }

    public void setVoteCountMovie(Integer voteCountMovie) {
        this.voteCountMovie = voteCountMovie;
    }
}
