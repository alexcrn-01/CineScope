package be.cinescope.cinescope_backend.Controllers.DTO;

import java.util.List;

public class UserStatsResponse {

    private Integer idUser;
    private long watchedMoviesCount;
    private long totalWatchTimeMinutes;
    private List<GenreStatResponse> favoriteGenres;

    public static UserStatsResponse of(Integer idUser, long watchedMoviesCount, long totalWatchTimeMinutes,
            List<GenreStatResponse> favoriteGenres) {
        UserStatsResponse response = new UserStatsResponse();
        response.idUser = idUser;
        response.watchedMoviesCount = watchedMoviesCount;
        response.totalWatchTimeMinutes = totalWatchTimeMinutes;
        response.favoriteGenres = favoriteGenres;
        return response;
    }

    public Integer getIdUser() {
        return idUser;
    }

    public void setIdUser(Integer idUser) {
        this.idUser = idUser;
    }

    public long getWatchedMoviesCount() {
        return watchedMoviesCount;
    }

    public void setWatchedMoviesCount(long watchedMoviesCount) {
        this.watchedMoviesCount = watchedMoviesCount;
    }

    public long getTotalWatchTimeMinutes() {
        return totalWatchTimeMinutes;
    }

    public void setTotalWatchTimeMinutes(long totalWatchTimeMinutes) {
        this.totalWatchTimeMinutes = totalWatchTimeMinutes;
    }

    public List<GenreStatResponse> getFavoriteGenres() {
        return favoriteGenres;
    }

    public void setFavoriteGenres(List<GenreStatResponse> favoriteGenres) {
        this.favoriteGenres = favoriteGenres;
    }
}
