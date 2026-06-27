package be.cinescope.cinescope_backend.Controllers.DTO;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

public class FavoriteRequest {

    @NotNull
    private Integer idMovie;

    @Min(1)
    @Max(4)
    private Integer positionUserFavorite;

    public Integer getIdMovie() {
        return idMovie;
    }

    public void setIdMovie(Integer idMovie) {
        this.idMovie = idMovie;
    }

    public Integer getPositionUserFavorite() {
        return positionUserFavorite;
    }

    public void setPositionUserFavorite(Integer positionUserFavorite) {
        this.positionUserFavorite = positionUserFavorite;
    }
}
