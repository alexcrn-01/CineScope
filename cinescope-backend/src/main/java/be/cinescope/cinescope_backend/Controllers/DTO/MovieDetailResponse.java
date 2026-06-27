package be.cinescope.cinescope_backend.Controllers.DTO;

import java.time.LocalDate;
import java.util.List;

import be.cinescope.cinescope_backend.Model.BL.Movie;

public class MovieDetailResponse {

    private Integer idMovie;
    private String titleMovie;
    private String originalTitleMovie;
    private String overviewMovie;
    private Integer runtimeMovie;
    private LocalDate releaseDateMovie;
    private String posterPathMovie;
    private Float averageRatingMovie;
    private Integer voteCountMovie;
    private List<GenreResponse> genres;
    private List<PersonResponse> directors;
    private List<PersonResponse> cast;

    public static MovieDetailResponse from(Movie movie, List<GenreResponse> genres, List<PersonResponse> directors,
            List<PersonResponse> cast) {
        MovieDetailResponse response = new MovieDetailResponse();
        response.idMovie = movie.getIdMovie();
        response.titleMovie = movie.getTitleMovie();
        response.originalTitleMovie = movie.getOriginalTitleMovie();
        response.overviewMovie = movie.getOverviewMovie();
        response.runtimeMovie = movie.getRuntimeMovie();
        response.releaseDateMovie = movie.getReleaseDateMovie();
        response.posterPathMovie = movie.getPosterPathMovie();
        response.averageRatingMovie = movie.getAverageRatingMovie();
        response.voteCountMovie = movie.getVoteCountMovie();
        response.genres = genres;
        response.directors = directors;
        response.cast = cast;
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

    public String getOriginalTitleMovie() {
        return originalTitleMovie;
    }

    public void setOriginalTitleMovie(String originalTitleMovie) {
        this.originalTitleMovie = originalTitleMovie;
    }

    public String getOverviewMovie() {
        return overviewMovie;
    }

    public void setOverviewMovie(String overviewMovie) {
        this.overviewMovie = overviewMovie;
    }

    public Integer getRuntimeMovie() {
        return runtimeMovie;
    }

    public void setRuntimeMovie(Integer runtimeMovie) {
        this.runtimeMovie = runtimeMovie;
    }

    public LocalDate getReleaseDateMovie() {
        return releaseDateMovie;
    }

    public void setReleaseDateMovie(LocalDate releaseDateMovie) {
        this.releaseDateMovie = releaseDateMovie;
    }

    public String getPosterPathMovie() {
        return posterPathMovie;
    }

    public void setPosterPathMovie(String posterPathMovie) {
        this.posterPathMovie = posterPathMovie;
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

    public List<GenreResponse> getGenres() {
        return genres;
    }

    public void setGenres(List<GenreResponse> genres) {
        this.genres = genres;
    }

    public List<PersonResponse> getDirectors() {
        return directors;
    }

    public void setDirectors(List<PersonResponse> directors) {
        this.directors = directors;
    }

    public List<PersonResponse> getCast() {
        return cast;
    }

    public void setCast(List<PersonResponse> cast) {
        this.cast = cast;
    }
}
