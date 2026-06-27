package be.cinescope.cinescope_backend.Controllers.DTO;

import be.cinescope.cinescope_backend.Model.BL.Genre;

public class GenreStatResponse {

    private Integer idGenre;
    private String nameGenre;
    private long watchedMoviesCount;

    public static GenreStatResponse of(Genre genre, long watchedMoviesCount) {
        GenreStatResponse response = new GenreStatResponse();
        response.idGenre = genre.getIdGenre();
        response.nameGenre = genre.getNameGenre();
        response.watchedMoviesCount = watchedMoviesCount;
        return response;
    }

    public Integer getIdGenre() {
        return idGenre;
    }

    public void setIdGenre(Integer idGenre) {
        this.idGenre = idGenre;
    }

    public String getNameGenre() {
        return nameGenre;
    }

    public void setNameGenre(String nameGenre) {
        this.nameGenre = nameGenre;
    }

    public long getWatchedMoviesCount() {
        return watchedMoviesCount;
    }

    public void setWatchedMoviesCount(long watchedMoviesCount) {
        this.watchedMoviesCount = watchedMoviesCount;
    }
}
