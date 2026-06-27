package be.cinescope.cinescope_backend.Model.BL;

import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "movie")
public class Movie {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_movie")
    private Integer idMovie;

    @Column(name = "tmdb_id_movie", unique = true)
    private Integer tmdbIdMovie;

    @Column(name = "title_movie", nullable = false, length = 255)
    private String titleMovie;

    @Column(name = "original_title_movie", length = 255)
    private String originalTitleMovie;

    @Column(name = "overview_movie", columnDefinition = "TEXT")
    private String overviewMovie;

    @Column(name = "runtime_movie")
    private Integer runtimeMovie;

    @Column(name = "release_date_movie")
    private LocalDate releaseDateMovie;

    @Column(name = "poster_path_movie", length = 255)
    private String posterPathMovie;

    @Column(name = "average_rating_movie")
    private Float averageRatingMovie;

    @Column(name = "vote_count_movie")
    private Integer voteCountMovie;

    public Movie() {
    }

    public Movie(String titleMovie) {
        this.titleMovie = titleMovie;
    }

    public Integer getIdMovie() {
        return idMovie;
    }

    public void setIdMovie(Integer idMovie) {
        this.idMovie = idMovie;
    }

    public Integer getTmdbIdMovie() {
        return tmdbIdMovie;
    }

    public void setTmdbIdMovie(Integer tmdbIdMovie) {
        this.tmdbIdMovie = tmdbIdMovie;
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
}
