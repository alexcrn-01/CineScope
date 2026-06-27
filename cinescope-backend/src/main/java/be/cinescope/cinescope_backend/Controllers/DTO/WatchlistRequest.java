package be.cinescope.cinescope_backend.Controllers.DTO;

import jakarta.validation.constraints.NotNull;

public class WatchlistRequest {

    @NotNull
    private Integer idMovie;

    public Integer getIdMovie() {
        return idMovie;
    }

    public void setIdMovie(Integer idMovie) {
        this.idMovie = idMovie;
    }
}
