package be.cinescope.cinescope_backend.Services.Tmdb.Dto;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;

public class TmdbMovieDetailDto {

    private Integer id;
    private String title;

    @JsonProperty("original_title")
    private String originalTitle;

    private String overview;
    private Integer runtime;

    @JsonProperty("release_date")
    private String releaseDate;

    @JsonProperty("poster_path")
    private String posterPath;

    @JsonProperty("vote_average")
    private Float voteAverage;

    @JsonProperty("vote_count")
    private Integer voteCount;

    private List<TmdbGenreDto> genres;
    private TmdbCreditsDto credits;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getOriginalTitle() {
        return originalTitle;
    }

    public void setOriginalTitle(String originalTitle) {
        this.originalTitle = originalTitle;
    }

    public String getOverview() {
        return overview;
    }

    public void setOverview(String overview) {
        this.overview = overview;
    }

    public Integer getRuntime() {
        return runtime;
    }

    public void setRuntime(Integer runtime) {
        this.runtime = runtime;
    }

    public String getReleaseDate() {
        return releaseDate;
    }

    public void setReleaseDate(String releaseDate) {
        this.releaseDate = releaseDate;
    }

    public String getPosterPath() {
        return posterPath;
    }

    public void setPosterPath(String posterPath) {
        this.posterPath = posterPath;
    }

    public Float getVoteAverage() {
        return voteAverage;
    }

    public void setVoteAverage(Float voteAverage) {
        this.voteAverage = voteAverage;
    }

    public Integer getVoteCount() {
        return voteCount;
    }

    public void setVoteCount(Integer voteCount) {
        this.voteCount = voteCount;
    }

    public List<TmdbGenreDto> getGenres() {
        return genres;
    }

    public void setGenres(List<TmdbGenreDto> genres) {
        this.genres = genres;
    }

    public TmdbCreditsDto getCredits() {
        return credits;
    }

    public void setCredits(TmdbCreditsDto credits) {
        this.credits = credits;
    }
}
