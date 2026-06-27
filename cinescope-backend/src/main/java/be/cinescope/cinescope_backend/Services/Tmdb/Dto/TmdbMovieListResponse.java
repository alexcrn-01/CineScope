package be.cinescope.cinescope_backend.Services.Tmdb.Dto;

import java.util.List;

public class TmdbMovieListResponse {

    private List<TmdbMovieRefDto> results;

    public List<TmdbMovieRefDto> getResults() {
        return results;
    }

    public void setResults(List<TmdbMovieRefDto> results) {
        this.results = results;
    }
}
